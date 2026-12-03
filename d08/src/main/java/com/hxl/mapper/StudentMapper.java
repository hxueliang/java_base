package com.hxl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hxl.entities.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/*
    如何使用xml方式配置自定义sql
    1.需要在resources中创建一个和Mapper类同名的xml文件以及相同的包路径
    2.xml中设置文档声明以及约束，自动生成，需要在根标签<mapper>中的namespace中设置映射Mapper接口的全类名
        全类名：包名.类名
    3.通过指定的标签配置指定的sql，其中id属性值必须和Mapper接口中的方法名一致
        标签：<select>、<insert>、<update>、<delete>等，
        例如：<insert id="findAll">
    4.如果是查询，需要设置resultType属性值，指定结果集的映射类型
        例如：<select id="findAll" resultType="com.hxl.entities.Student">
                select * from xl_student
             </select>
 */
@Mapper
public interface StudentMapper extends BaseMapper<Student> {
    // 自定义SQL，注解方式
    // @Select("select * from xl_student")
    public List<Student> findAll();
}
