package com.hxl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxl.entities.Student;
import com.hxl.mapper.StudentMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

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

    /*
        动态SQL-1.mp的方式：单表动态sql查询
     */
    @Test
    public void testSelectDynamicSQL() {
        String name = "李";
        // String name = "";
        // String name = null;
        Integer age = 19;
        // Integer age = null;

        LambdaQueryWrapper<Student> lqw = new LambdaQueryWrapper<>();
        lqw.like(name != null && name.length() > 0, Student::getName, name)
                .eq(age != null, Student::getAge, age);
        List<Student> students = studentMapper.selectList(lqw);
        students.forEach(System.out::println);
    }

    /*
        动态SQL-2.xml的方式：单表/多表动态sql查询
    */
    @Test
    public void testSelectDynamicSQL2() {
        String name = "李";
        // String name = "";
        // String name = null;
        Integer age = 19;
        // Integer age = null;

        List<Student> students = studentMapper.findByCondition(name, age);
        students.forEach(System.out::println);
    }

    @Test
    public void testDeleteByAgesDynamicSQL() {
        int i = studentMapper.deleteByAges(22, 29, 35);
        System.out.println(i);
    }

}
