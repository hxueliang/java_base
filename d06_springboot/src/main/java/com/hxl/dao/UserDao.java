package com.hxl.dao;

import com.hxl.pojo.User;
import org.springframework.stereotype.Repository;

import java.util.List;

// @Component
@Repository
public class UserDao {
    public List<User> findAll() {

        System.out.println("        Dao-1.接收service层传来的数据");

        System.out.println("        Dao-2.数据库操作：CRUD");
        List<User> users = List.of(
                new User("张三", "zhangsan", 18, "12345678901"),
                new User("李四", "lisi", 19, "12345678902"),
                new User("王五", "wangwu", 20, "12345678903")
        );

        System.out.println("        Dao-3.返回结果给service层");
        return users;
    }
}
