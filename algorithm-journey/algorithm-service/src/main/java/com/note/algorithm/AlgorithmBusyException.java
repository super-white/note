package com.note.algorithm;

/** 并发额度已满，请求应返回 503。 */
public class AlgorithmBusyException extends RuntimeException {

    public AlgorithmBusyException(String message) {
        super(message);
    }
}
