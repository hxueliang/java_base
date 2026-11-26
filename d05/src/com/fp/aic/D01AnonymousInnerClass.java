package com.fp.aic;


/*
    目标：如何快速创建子类对象(子类以后包含实现类！！)
    匿名内部类：
        new 已知类型 | 已知接口类型 (对参数赋值) {
            对方法重写
        }
 */
public class D01AnonymousInnerClass {
    public static void main(String[] args) {
        interfaceDemo();
        System.out.println();

    }

    private static void interfaceDemo() {
        D01InterfaceA a = new D01InterfaceA() {
            @Override
            public void method() {
                System.out.println("我是重写接口的抽象方法");
            }
        };
        a.method();
    }
}
