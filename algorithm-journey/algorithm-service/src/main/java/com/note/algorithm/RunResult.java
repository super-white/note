package com.note.algorithm;

/**
 * 一次算法执行的返回体。
 *
 * @param id        算法 id
 * @param output    该次执行捕获到的 stdout + stderr 文本
 * @param elapsedMs 耗时（毫秒）
 * @param timedOut  是否因为超时被中断
 * @param error     抛出异常时的摘要，正常结束为 null
 */
public record RunResult(String id, String output, long elapsedMs, boolean timedOut, String error) {
}
