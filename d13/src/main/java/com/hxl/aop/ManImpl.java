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

    @Override
    public String joint(String a, String b) {
        return "".concat(a).concat("和").concat(b);
    }
}
