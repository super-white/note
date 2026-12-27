package com.note.algorithm;

import java.util.List;

/**
 * 执行请求体。
 *
 * @param id        算法 id，形如 {@code class034.A05Complexity}
 * @param args      传给 main 的参数，绝大多数刷题类用不到，可为 null
 * @param input     喂给 System.in 的文本，仓库里 685 个类会读标准输入，没有输入会立刻 EOF
 * @param timeoutMs 本次执行超时，缺省取 algorithm.default-timeout-ms
 */
public record RunRequest(String id, List<String> args, String input, Integer timeoutMs) {
}
