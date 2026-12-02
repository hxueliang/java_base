package com.hxl.entities;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
// @TableName("xl_student")
public class Student {
    /*
        IdType.AUTO: 默认走数据库自己策略, 如果手动给了则使用手动给的
        IdType.INPUT: 手动输入, 如果没有手动输入, 则使用数据库自己的主键管理机制
        IdType.UUID: 使用UUID
        IdType.NONE: 不使用主键
        IdType.ASSIGN_ID: 手动输入, 如果没有手动输入, 则使用雪花算法生成
        IdType.ASSIGN_UUID: 使用UUID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private Integer age;
}
