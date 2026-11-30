package com.fp.b01aic;


/*
    目标：如何快速创建子类对象(子类以后包含实现类！！)
    匿名内部类：
        new 已知类型 | 已知接口类型 (对参数赋值) {
            对方法重写
        }
    注意事项:
        匿名内部类也是类, 会在磁盘中形成物理.class文件
        匿名内部类本质创建一个已知类或者已知接口的子类对象
        当我们重写的方法超过4个时候不建议使用匿名内部类
        当我们重写方法过于复杂, 内容比较多, 也不建议使用内部类
        当子类对象很多地方都要使用的时候, 不建议使用匿名内部类，复用性很差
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
