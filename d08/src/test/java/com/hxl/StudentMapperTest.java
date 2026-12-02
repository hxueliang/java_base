package com.hxl;

import com.hxl.entities.Student;
import com.hxl.mapper.StudentMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudentMapperTest {
    // 注入容器中的Bean
    @Autowired
    private StudentMapper studentMapper;

    @Test
    public void testAdd() {
        Student student = new Student(null, "小花", 18);
        int insert = studentMapper.insert(student);
        System.out.println(insert);
    }
}
