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
    DI：依赖注入，从IOC容器中通过类型获取对象
        @Autowired：从IOC容器中获取对应类型的对象赋值给当前属性
            如果一个类型的bean在IOC容器中有多个该如何处理
                1.不要手贱在IOC容器中存放多个相同类型的bean（常用）
                2.使用@Qualifier("bean的id")注解，指定要获取的bean的id。(不常用，因为要改@Autowired所在的层，相当于两层耦合了)
                3.使用@Primary注解，指定默认的bean。(不常用)
                4.使用@Resource(name="bean的名字")注解，指定要获取的bean的id。(不常用)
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
