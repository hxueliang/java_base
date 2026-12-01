package com.hxl.controller;

import com.hxl.pojo.User;
import com.hxl.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/*
    IOC：控制反转，将对象的创建权交给spring容器管理，让spring容器帮我们创建对象，并将对象存入IOC容器中
        @Component：标注当前类的对象需要被放到IOC容器中，专门用于标注普通层的beam
            @Controller：专门用于标注控制层的beam
            @Service：专门用于标注服务层的beam
            @Repository：专门用于标注dao层的beam
            他们三个和@Component功能一样，只是标注的场景不同
 */
@RestController
public class UserController {
    @Autowired // 此注解标注在属性上, 表示从Spring容器中获取UserService类型的对象赋值给当前属性userService
    private UserService userService;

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
