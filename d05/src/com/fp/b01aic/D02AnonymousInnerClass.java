package com.fp.b01aic;

public class D02AnonymousInnerClass {
    public static void main(String[] args) {
        interfaceDemo();
        System.out.println();

    }

    private static void interfaceDemo() {
        D02ClassA a = new D02ClassA() {
            @Override
            public void method1() {
                System.out.println("我是重写抽象类的抽象方法1");
            }

            @Override
            public void method2() {
                System.out.println("我是重写抽象类的抽象方法2");
            }
        };
        a.method1();
        a.method2();
    }
}
