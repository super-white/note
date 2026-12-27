package com.note.algorithm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/**
 * 执行器：反射调用 main，捕获输出，加超时和并发闸门。
 *
 * <p>为什么默认并发 1：仓库里的刷题类大量使用 {@code static} 字段和全局缓存，
 * 并发调用会互相污染结果。这里先用信号量串行化（面试演示场景完全够用）；
 * 真要并发，先确认对应类是无状态的，再把 {@code algorithm.max-concurrency} 调大。
 */
@Component
public class AlgorithmRunner {

    private static final Logger log = LoggerFactory.getLogger(AlgorithmRunner.class);

    private final AlgorithmRegistry registry;
    private final Semaphore gate;
    private final int defaultTimeoutMs;
    private final int maxTimeoutMs;
    private final long queueWaitMs;

    public AlgorithmRunner(AlgorithmRegistry registry,
                           @Value("${algorithm.max-concurrency:1}") int maxConcurrency,
                           @Value("${algorithm.default-timeout-ms:3000}") int defaultTimeoutMs,
                           @Value("${algorithm.max-timeout-ms:10000}") int maxTimeoutMs,
                           @Value("${algorithm.queue-wait-ms:2000}") long queueWaitMs) {
        this.registry = registry;
        this.gate = new Semaphore(Math.max(1, maxConcurrency), true);
        this.defaultTimeoutMs = defaultTimeoutMs;
        this.maxTimeoutMs = Math.max(defaultTimeoutMs, maxTimeoutMs);
        this.queueWaitMs = queueWaitMs;
    }

    public RunResult run(String id, List<String> args, String input, Integer timeoutMs) {
        Method main = registry.mainMethod(id); // 不存在会抛 NoSuchElementException
        int timeout = timeoutMs == null ? defaultTimeoutMs : Math.min(Math.max(timeoutMs, 100), maxTimeoutMs);

        if (!acquire()) {
            throw new AlgorithmBusyException("当前有算法正在执行，请稍后重试");
        }
        try {
            return execute(id, main, args, input, timeout);
        } finally {
            gate.release();
        }
    }

    private boolean acquire() {
        try {
            return gate.tryAcquire(queueWaitMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private RunResult execute(String id, Method main, List<String> args, String input, int timeoutMs) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream(16 * 1024);
        PrintStream sink = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        String[] argv = args == null ? new String[0] : args.toArray(new String[0]);
        // 输入按 UTF-8 编码喂给 System.in；demo 里的 InputStreamReader 用平台字符集解码，
        // 所以服务启动时要带 -Dfile.encoding=UTF-8（见 README / pom 的 jvmArguments）
        InputStream source = input == null || input.isEmpty()
                ? ThreadBoundConsole.emptyInput()
                : new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        Throwable[] failure = new Throwable[1];

        long start = System.nanoTime();
        // 每轮执行前换一层干净的 System.out / System.err：上一轮的 PrintStream 若在并发写/中断中
        // 进过 trouble 状态，会把后续所有写入静默丢弃（表现为"第一次有输出，之后全是空"）
        ThreadBoundConsole.refresh();
        Thread worker = new Thread(() -> {
            ThreadBoundConsole.bind(sink, source);   // ThreadLocal 必须在执行线程里绑定
            try {
                main.invoke(null, (Object) argv);
            } catch (InvocationTargetException e) {
                failure[0] = e.getCause() != null ? e.getCause() : e;
            } catch (Throwable t) {
                failure[0] = t;
            } finally {
                ThreadBoundConsole.unbind();
            }
        }, "algo-" + id);

        worker.setDaemon(true);              // 超时后无法强杀（Thread.stop 已废弃），只能放弃并让它自生自灭
        worker.start();
        try {
            worker.join(timeoutMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long elapsedMs = (System.nanoTime() - start) / 1_000_000L;
        boolean timedOut = worker.isAlive();
        if (timedOut) {
            worker.interrupt();
        }

        if (failure[0] != null) {
            failure[0].printStackTrace(sink);
            sink.flush();
        }

        String output = buffer.toString(StandardCharsets.UTF_8);
        String error = failure[0] == null ? null : failure[0].getClass().getName() + ": " + failure[0].getMessage();
        log.debug("run {} -> chars={} timedOut={}", id, output.length(), timedOut);
        return new RunResult(id, output, elapsedMs, timedOut, error);
    }
}
