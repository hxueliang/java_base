package com.hxl.service.impl;

import com.hxl.entities.Student;
import com.hxl.mapper.StudentMapper;
import com.hxl.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<Student> findAll() {
        // 1.接受前端参数
        // 2.业务处理数据
        // 3.调用dao层进行查询/持久化存储数据,并且得到dao层的结果
        // List<Student> students = studentMapper.selectList(null);
        List<Student> students = studentMapper.findAll();
        // 4.将结果返回给controller层
        return students;
    }
}
