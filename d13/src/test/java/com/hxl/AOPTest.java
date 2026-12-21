package com.hxl;

import com.hxl.aop.Man;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AOPTest {
    @Autowired
    private Man man;

    @Test
    public void testManEnhance() {
        man.fnA();
        man.fnB();
    }

    @Test
    public void testAdd() {
        String s = man.joint("   我   ", "   你   ");
        System.out.println(s);
    }

    @Test
    public void testLog() {
        man.fnA();
        System.out.println();
        man.fnB();
    }
}
