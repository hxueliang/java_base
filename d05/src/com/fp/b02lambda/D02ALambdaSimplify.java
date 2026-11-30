package com.fp.b02lambda;

/**
 * Lambda的简化格式
 * 1.参数的数据类型可以省略
 * 2.参数一只一个的时候()可以省略
 * 2.方法体只有一行的时候{}可以省略，{}一旦省略 return 和分号也需要省略
 */
public class D02ALambdaSimplify {
    public static void main(String[] args) {
        D02InterfaceA a = n -> n * 2;
        int res = a.method(5);
        System.out.println(res);
    }
}
