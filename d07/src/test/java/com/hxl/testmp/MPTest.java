package com.hxl.testmp;

import com.hxl.dao.StudentDao;
import com.hxl.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MPTest {
    @Autowired
    private StudentDao studentDao;

    @Test
    public void testSelectAll() {
        List<Student> list = studentDao.selectList(null);
        for (Student student : list) {
            System.out.println(student);
        }
    }
}
