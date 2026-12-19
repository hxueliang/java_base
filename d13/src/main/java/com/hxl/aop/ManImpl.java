package com.hxl.aop;

import org.springframework.stereotype.Component;

@Component
public class ManImpl implements Man {
    @Override
    public void fnA() {
        System.out.println("fnA");
    }

    @Override
    public void fnB() {
        System.out.println("fnB");
        // int i = 10 / 0;
    }
}
