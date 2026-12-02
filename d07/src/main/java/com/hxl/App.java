package com.hxl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动类：
 * 1. @SpringBootApplication 本身就是一个 @SpringBootConfiguration
 * 2. @SpringBootTest 会从测试类所在包逐级向上查找启动类，找到后加载完整 Spring 容器
 * 3. 测试类 com.hxl.testjdbc.JDBCTest 能向上找到 com.hxl.App，所以无需额外配置
 */
@SpringBootApplication
public class App {
    public static void main(String[] args) {
        // 启动SpringBoot应用
        SpringApplication.run(App.class, args);
    }
}
