package com.hxl.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class Test {
    public static void main(String[] args) {
        Man m = new ManImpl();

        m.fnA();
        m.fnB();
        System.out.println("------------------");

        // 创建代理
        Man proxy = (Man) Proxy.newProxyInstance(
                m.getClass().getClassLoader(),
                new Class[]{Man.class},
                new InvocationHandler() {

                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        if (method.getName().equals("fnB")) {
                            // 是指定的方法则增加
                            Object invoke = method.invoke(m, args);
                            System.out.println("我是proxy，我在增强fnB");
                            return invoke;
                        } else {
                            // 不是则用原对调method
                            return method.invoke(m, args);
                        }
                    }
                }
        );
        // 通过代理调Man的方法
        proxy.fnA();
        proxy.fnB();
    }
}
