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

    @Test
    public void testInsert() {
        Student student = new Student(6, "小明", 18);
        int insert = studentDao.insert(student);
        System.out.println(insert);
    }

    @Test
    public void testSelectById() {
        Student student = studentDao.selectById(4);
        System.out.println(student);
    }

    @Test
    public void testSelectByIds() {
        List<Student> list = studentDao.selectByIds(List.of(1, 3, 4));
        list.forEach(System.out::println);
    }

    @Test
    public void testUpdateById() {
        Student student = new Student(6, "大明", 19);
        int i = studentDao.updateById(student);
        System.out.println(i);
    }

    @Test
    public void testDeleteById() {
        int i = studentDao.deleteById(6);
        System.out.println(i);
    }

    @Test
    public void testDeleteByIds() {
        int i = studentDao.deleteByIds(List.of(3, 5));
        System.out.println(i);
    }
}
