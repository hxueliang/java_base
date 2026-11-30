package com.maventest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class D01Student {
    private String name;
    private int age;

    public void study() {
        System.out.println(this.name + " 正在学习");
    }
}
