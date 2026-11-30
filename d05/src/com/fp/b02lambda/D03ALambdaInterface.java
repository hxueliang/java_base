package com.fp.b02lambda;

/*
    优化接口参数
 */
public class D03ALambdaInterface {
    public static void main(String[] args) {
        test(() -> System.out.println("通过接口参数，重写method，我的好朋友是hxl"));
        System.out.println("--------------");
        test(() -> System.out.println("我的好朋友是hxl"));

    }

    public static void test(D03InterfaceA a) {
        for (int i = 0; i < 5; i++) {
            if (i % 2 == 0) {
                a.method();
            } else {
                System.out.println("找朋友");
            }
        }
    }
}
