package com.note;

import com.note.algorithm.ThreadBoundConsole;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动入口。
 * <p>注意第一行：必须在 Spring 起来之前把 System.out/err 换成"按线程分流"的代理流，
 * 否则日志框架会先抓住原始流，后面再换就晚了。
 */
@SpringBootApplication
public class NoteApplication {

    public static void main(String[] args) {
        ThreadBoundConsole.install();
        SpringApplication.run(NoteApplication.class, args);
    }
}
