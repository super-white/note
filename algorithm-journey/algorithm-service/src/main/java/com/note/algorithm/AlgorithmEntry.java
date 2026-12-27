package com.note.algorithm;

/**
 * 一个可执行的算法入口。
 *
 * @param pkg  包名，例如 class034
 * @param name 类名，例如 A05Complexity
 */
public record AlgorithmEntry(String pkg, String name) {

    public String id() {
        return pkg + "." + name;
    }

    public static AlgorithmEntry ofFullName(String fqn) {
        int dot = fqn.lastIndexOf('.');
        return dot < 0 ? new AlgorithmEntry("", fqn) : new AlgorithmEntry(fqn.substring(0, dot), fqn.substring(dot + 1));
    }
}
