package com.fp.b04exception;

/*
    目标：理解异常是什么、异常分类
    异常：程序在编译或运行过程中，出现的不正常现象叫异常。
    分类：
        Throwable
            Error：
                大部分描述的是硬件相关问题，程序员很少处理，和我们关系不大。
            Exception
                编译时异常：描述专业性问题，编译期间就会有错误提醒，必须处理这个异常后才能继续编码。
                运行时异常：描述常识性问题，编译期间不会有错误提醒，只有运行的时候发现有问题才会报错。
    JVM处理异常：
        1.创建一个异常对象
        2.将异常信息使用红色文字展示到控制台
        3.终止程序
    自己处理异常：
        1.抛异常：延迟处理异常
            throws
        2.抓异常：
            try...catch
            try...catch...finally
            当catch中异常类型有继承关系时，大类型需要放到后面
 */
public class D01ExceptionBase {
    public static void main(String[] args) {
        System.out.println("程序开始");
        int a = 10;
        int b = 0;
        System.out.println(a / b); // 底层创建一个异常对象，将异常信息展示到控制台，而且彩红色文字，终止程序
        System.out.println("程序结束");
    }
}
