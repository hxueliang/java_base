package com.fp.b04exception;

/*
    目标：
        1.学会使用异常描述自己的问题
        2.自定义异常
    步骤：
        1.定义一个类继承Exception或者RuntimeException
        2.重写无参构造方法和带String参数的构造方法
        3.通过throw将创建的异常扔给调用者
 */
public class D04ACustomException {
    public static void main(String[] args) {
        D04Student s = new D04Student("hxl", 180);
        System.out.println(s.getName() + " " + s.getAge());
    }
}
