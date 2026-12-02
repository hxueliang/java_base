package com.hxl.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
// @TableName("xl_student")
public class Student {
    private Integer id;
    private String name;
    private Integer age;
}
