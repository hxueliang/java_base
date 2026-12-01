package com.hxl.controller;

import com.hxl.pojo.User;
import com.hxl.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    private UserService userService = new UserService();

    @RequestMapping("/findAll")
    public List<User> findAll() {

        System.out.println("Controller-1.接收前端数据");
        System.out.println("Controller-2.封装数据");
        System.out.println("Controller-3.将数据传给service层，并得到结果");
        List<User> users = userService.findAll();

        System.out.println("Controller-4.返回结果给前端");
        return users;
    }
}
