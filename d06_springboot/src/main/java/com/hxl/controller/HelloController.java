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
/*
    建议将应用接口功能分成三层，每层一个包，包的名称建议使用以下命名：
        1. controller层：处理用户请求，返回结果
            1.接收前端数据
            2.封装数据
            3.将数据传给service层，并得到结果
            4.返回结果给前端
        2. service层：处理业务逻辑
            1.接收controller层传来的数据
            2.业务处理：数据验证、业务计算、调用其他服务等
            3.调用dao层，完成数据的持久化
            4.返回结果给controller层
        3. dao层：处理数据访问，与数据库交互
            1.接收service层传来的数据
            2.数据库操作：CRUD
            3.返回结果给service层
 */
@RestController
public class HelloController {
    @RequestMapping("/hello")
    public String sayHello(String name) {
        System.out.println("Received request for name: " + name);
        return "Hello, " + name + "!";
    }
}
