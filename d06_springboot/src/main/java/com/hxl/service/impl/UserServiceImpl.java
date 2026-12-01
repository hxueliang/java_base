package com.hxl.service.impl;

import com.hxl.dao.UserDao;
import com.hxl.pojo.User;
import com.hxl.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// @Component // 此注解标注在类上, 表示创建当前类对象, 并且将此对象放入Spring容器中
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;

    public List<User> findAll() {

        System.out.println("    Service-0.第一种方案");
        System.out.println("    Service-1.接收controller层传来的数据");
        System.out.println("    Service-2.业务处理：数据验证、业务计算、调用其他服务等");
        System.out.println("    Service-3.调用dao层，完成数据的持久化");
        List<User> users = userDao.findAll();

        System.out.println("    Service-4.返回结果给controller层");
        return users;
    }
}
