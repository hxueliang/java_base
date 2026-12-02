package com.hxl.testjdbc;

/*
    测试：
        白盒测试：所有代码以及测试逻辑可以清晰的看到源码，比较难，需要测试人员会写逻辑
        灰盒测试：一部分是封装好的，一部分是测试逻辑，测试人员需要会写一些逻辑。比如用for跑100次测试
        黑盒测试：第三方将测试案例编写好，并封装好，不让外界看到内部逻辑，测试人员只需要输入参数，查看结果是否符合预期
    备注：因为test目录被git忽略，所以需要使用以下命令强制添加：git add ./d07/src/test/java/com/hxl/testjdbc/JDBCTest.java -f
 */

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SpringBootTest // 集成IOC容器，可以获取IOC容器中的对象
public class JDBCTest {
    @Value("${spring.datasource.password}")
    private String password;

    /*
        测试用例，测试方法
        1.测试方法名推荐：test+要测试的方法名
        2.测试方法不能有参数
        3.测试方法不能有返回值
     */
    @Test
    public void test() throws SQLException, ClassNotFoundException {
        // 注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 获取连接
        // Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db001?useUnicode=true&characterEncoding=utf-8&zeroDateTimeBehavior=convertToNull&transformedBitIsBoolean=true&allowMultiQueries=true&allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=Asia/Shanghai", "root", "Root@123456");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db001", "root", password);
        // 获取执行者对象
        java.sql.Statement statement = connection.createStatement();
        // 执行SQL
        String sql = "select * from db001.student";
        java.sql.ResultSet resultSet = statement.executeQuery(sql);
        // 处理结果
        while (resultSet.next()) {
            String s = resultSet.getString("id") + " " +
                    resultSet.getString("name") + " " +
                    resultSet.getString("age");
            System.out.println(s);
        }
        // 释放资源
        resultSet.close();
        statement.close();
        connection.close();
    }
}
