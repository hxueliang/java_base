package com.hxl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动类：
 * 1. 创建一个类
 * 2. 添加@SpringBootApplication注解
 * 3. 添加main方法
 * 4. 启动应用：点击运行main方法
 * 5. 访问应用：http://localhost:8080/hello?name=xxx
 */
@SpringBootApplication
public class App {
    public static void main(String[] args) {
        // 启动SpringBoot应用
        SpringApplication.run(App.class, args);
    }
}
