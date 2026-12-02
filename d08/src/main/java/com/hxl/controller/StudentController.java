package com.hxl.controller;

import com.hxl.entities.Student;
import com.hxl.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // 标注是一个应用接口类, 只有标注这个注解, spring才会解析里面所有的方法, 将请求方式也好, 请求路径也好和 方法进行绑定
@RequestMapping("/students") // 为了区分别的应用接口的方法, 相当于给我们Student应用接口设置统一的前缀路径
public class StudentController {

    @RequestMapping("/hello")
    public String sayHello(String name) {
        System.out.println("Received request for name: " + name);
        return "Hello, " + name + "!";
    }


    @Autowired
    private StudentService studentService;

    // @RequestMapping("/findAll") // http://localhost:8080/students/findAll
    @GetMapping // get请求 http://localhost:8080/students
    public List<Student> findAll() {
        // 1.接受前端参数
        // 2.如果参数比较多复杂, 需要封装数据
        // 3.调用service层处理数据, 得到业务层的结果
        List<Student> list = studentService.findAll();
        // 4.将结果返回给前端
        return list;
    }

}
