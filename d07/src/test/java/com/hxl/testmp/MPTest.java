package com.hxl.testmp;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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

    @Test
    public void testUpdateWrapper() {
        LambdaQueryWrapper<Student> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Student::getName, "王五五");
        Student student = new Student();
        student.setName("小明");
        student.setAge(25);
        int update = studentDao.update(student, lqw);
        System.out.println(update);
    }

    @Test
    public void testDeleteWrapper() {
        LambdaQueryWrapper<Student> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Student::getAge, 18);
        int delete = studentDao.delete(lqw);
        System.out.println(delete);
    }

    @Test
    public void testQueryWrapper() {
        /*
            条件查询
                基础条件：
                    >：gt
                    <：lt
                    >=：ge
                    <=：le
                    =：eq
                    !=：ne
                简化条件：
                    between 小值 and 大值
                    xxx in (值1, 值2...)
                null：
                    is null：
                    is not null：
                模糊查询：
                    like：
                    likeRight：
                    likeLeft：
                    %：匹配任意字符
                    _：匹配任意一个字符
         */
        QueryWrapper<Student> qw = new QueryWrapper<>();
        // UpdateWrapper<Student> qw = new UpdateWrapper<>();

        // qw.gt("age", 20); // > 20
        // qw.ge("age", 19).le("age", 20); // >= 19 and <= 20
        // qw.lt("age", 19).or().gt("age", 20); // < 19 or > 20
        // qw.between("age", 18, 20); // >= 18 and <= 20
        // qw.in("age", 18, 20); // = 18 or = 20
        // qw.isNotNull("age");
        // qw.like("name", "张"); // %张%
        qw.likeRight("name", "张"); // 张%

        List<Student> list = studentDao.selectList(qw);
        list.forEach(System.out::println);
    }

    @Test
    public void testLambdaQueryWrapper() {
        /*
            条件查询
                基础条件：
                    >：gt
                    <：lt
                    >=：ge
                    <=：le
                    =：eq
                    !=：ne
                简化条件：
                    between 小值 and 大值
                    xxx in (值1, 值2...)
                null：
                    is null：
                    is not null：
                模糊查询：
                    like：
                    likeRight：
                    likeLeft：
                    %：匹配任意字符
                    _：匹配任意一个字符
         */
        LambdaQueryWrapper<Student> qw = new LambdaQueryWrapper<>();
        // LambdaUpdateWrapper<Student> qw = new LambdaUpdateWrapper<>();

        // qw.gt(Student::getAge, 20); // > 20
        // qw.ge(Student::getAge, 19).le(Student::getAge, 20); // >= 19 and <= 20
        // qw.lt(Student::getAge, 19).or().gt(Student::getAge, 20); // < 19 or > 20
        // qw.between(Student::getAge, 18, 20); // >= 18 and <= 20
        // qw.in(Student::getAge, 18, 20); // = 18 or = 20
        // qw.isNotNull(Student::getAge);
        // qw.like(Student::getName, "张"); // %张%
        qw.likeRight(Student::getName, "张"); // 张%

        List<Student> list = studentDao.selectList(qw);
        list.forEach(System.out::println);
    }

    @Test
    public void testSelectOrder() {
        LambdaQueryWrapper<Student> qw = new LambdaQueryWrapper<>();
        // LambdaUpdateWrapper<Student> qw = new LambdaUpdateWrapper<>();

        qw
                .select(Student::getName, Student::getAge) // 投影
                .orderByDesc(Student::getAge) // 排序
                .orderByAsc(Student::getName);

        List<Student> list = studentDao.selectList(qw);
        list.forEach(System.out::println);
    }

    @Test
    public void testSelectPage() {
        Page<Student> page = new Page<>(1, 5);
        studentDao.selectPage(page, null);
        List<Student> records = page.getRecords();
        for (Student record : records) {
            System.out.println(record);
        }
    }
}
