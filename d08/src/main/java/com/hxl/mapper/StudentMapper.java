package com.hxl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hxl.entities.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {
    // 自定义SQL，注解方式
    @Select("select * from xl_student")
    public List<Student> findAll();
}
