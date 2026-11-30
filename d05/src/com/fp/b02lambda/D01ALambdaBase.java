package com.fp.b02lambda;

/*
    目标：lambda是JDK 8之后引入的一种新的函数式编程的语法，用于简化匿名内部类的写法

    函数式接口：接口中只有一个抽象方法的接口，称为函数式接口，可以通过@FunctionalInterface注解效验
    格式：
        (唯一抽象方法的参数) -> {
            方法重写
        }
 */
public class D01ALambdaBase {
    public static void main(String[] args) {
        D01InterfaceA a = () -> {
            System.out.println("使用Lambda方式重写method方法");
        };
        a.method();
    }
}
