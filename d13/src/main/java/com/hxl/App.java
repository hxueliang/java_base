package com.hxl;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy // 开启AOP，才会扫描@Aspect注解
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}