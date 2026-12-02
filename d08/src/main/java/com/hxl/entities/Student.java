package com.hxl.entities;

import com.baomidou.mybatisplus.annotation.TableField;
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
    // @TableId(type = IdType.AUTO)
    private Integer id;
    @TableField("name") // 注解用于标注实体类普通属性和表中的普通列不一致的问题,
    private String username;
    private Integer age;
    @TableField(exist = false) // 属性在表中不存在的问题
    private String email;
}
