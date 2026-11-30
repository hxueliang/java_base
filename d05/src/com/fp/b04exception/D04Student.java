package com.fp.b04exception;

public class D04Student {
    private String name;
    private int age;

    public D04Student() {
    }

    public D04Student(String name, int age) {
        this.setName(name);
        this.setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new D04AgeOutOfBoundsExceptions("年龄设置异常，你是人类吗？");
        }
        this.age = age;
    }
}
