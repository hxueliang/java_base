package com.hxl.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hxl.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

@Mapper // 代替 @Component @Repository，mybatis会创建该接口的实现类，并将实现类对象放入IOC容器中，实现开箱即用
public interface StudentDao extends BaseMapper<Student> { // <Student>: 实体类，对应数据库中的表
}
