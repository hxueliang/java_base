package com.hxl.service;

import com.hxl.dao.UserDao;
import com.hxl.pojo.User;

import java.util.List;

public class UserService {
    private UserDao userDao = new UserDao();

    public List<User> findAll() {

        System.out.println("    Service-1.接收controller层传来的数据");
        System.out.println("    Service-2.业务处理：数据验证、业务计算、调用其他服务等");
        System.out.println("    Service-3.调用dao层，完成数据的持久化");
        List<User> users = userDao.findAll();

        System.out.println("    Service-4.返回结果给controller层");
        return users;
    }
}
