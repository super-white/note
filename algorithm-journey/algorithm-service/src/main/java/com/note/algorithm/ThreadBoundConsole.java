package com.note.algorithm;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * 按线程分流的 System.out / System.err / System.in。
 *
 * <p>刷题代码几乎都是 {@code System.out.println(...)} 出结果、{@code new Scanner(System.in)} 读输入，
 * 想把它变成 API 就必须截获标准流。但 {@code System.setOut/In} 是全局的，并发请求会互相抢——所以：
 * <ul>
 *   <li>启动时只替换<b>一次</b>，换成代理流；</li>
 *   <li>代理流按当前线程的 {@link ThreadLocal} 决定读写哪个缓冲区，没绑定的线程读到 EOF、写到控制台。</li>
 * </ul>
 * 输出代理必须重写 {@code write(byte[], int, int)}：否则 UTF-8 中文会被逐字节拆开写坏。
 */
public final class ThreadBoundConsole {

    private static final ThreadLocal<PrintStream> SINK = new ThreadLocal<>();
    private static final ThreadLocal<InputStream> SOURCE = new ThreadLocal<>();
    private static final InputStream EOF = new ByteArrayInputStream(new byte[0]);
    private static volatile boolean installed;
    private static PrintStream fallbackOut;
    private static PrintStream fallbackErr;

    private ThreadBoundConsole() {
    }

    public static synchronized void install() {
        if (installed) {
            return;
        }
        fallbackOut = System.out;
        fallbackErr = System.err;
        wrapStandardStreams();
        System.setIn(new InputStream() {
            @Override
            public int read() throws IOException {
                return source().read();
            }

            @Override
            public int read(byte[] b, int off, int len) throws IOException {
                return source().read(b, off, len);
            }

            @Override
            public int available() throws IOException {
                return source().available();
            }
        });
        installed = true;
    }

    /**
     * 重建一层 System.out / System.err 包装。
     *
     * <p>为什么要每次执行前重建：{@link PrintStream} 内部带着字符缓冲区，一旦某次写入抛过
     * IOException（比如上一轮执行线程被中断、或写入发生在这种全局流的锁竞争里），它会把
     * trouble 标记永久置上，之后所有写入都被静默丢弃——表现就是"第一次调用有输出，之后全是空"。
     * 每轮换一个新的 PrintStream，最外层状态永远是干净的；真正的分流逻辑在 proxy 里，不受影响。
     */
    public static synchronized void refresh() {
        if (!installed) {
            return;
        }
        wrapStandardStreams();
    }

    private static void wrapStandardStreams() {
        System.setOut(new PrintStream(proxy(fallbackOut), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(proxy(fallbackErr), true, StandardCharsets.UTF_8));
    }

    private static OutputStream proxy(PrintStream fallback) {
        return new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                target(fallback).write(b);
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                target(fallback).write(b, off, len);
            }

            @Override
            public void flush() throws IOException {
                target(fallback).flush();
            }
        };
    }

    private static PrintStream target(PrintStream fallback) {
        PrintStream bound = SINK.get();
        return bound != null ? bound : fallback;
    }

    private static InputStream source() {
        InputStream bound = SOURCE.get();
        return bound != null ? bound : EOF;
    }

    public static InputStream emptyInput() {
        return EOF;
    }

    /** 只能在真正执行算法的那条线程里调用。 */
    public static void bind(PrintStream sink, InputStream source) {
        SINK.set(sink);
        SOURCE.set(source != null ? source : EOF);
    }

    public static void unbind() {
        SINK.remove();
        SOURCE.remove();
    }
}
