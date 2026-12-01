package com.hxl.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 应用接口类：
 * 1. 创建一个类，建议使用Controller结尾，表示这是一个控制器类，处理用户请求
 * 2. 添加@RestController注解，标注这个类是应用接口类，表示这个类中的所有方法返回值都是响应体的内容
 * 3. 添加一个方法，方法的返回值作为响应体的内容
 * 4. 添加@RequestMapping注解，指定请求的URL路径
 * 5. 添加返回值，方法的返回值作为响应体的内容，表示响应体的内容是返回值
 */
@RestController
public class HelloController {
    @RequestMapping("/hello")
    public String sayHello(String name) {
        System.out.println("Received request for name: " + name);
        return "Hello, " + name + "!";
    }
}
