package com.fp.b04exception;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class D03ExceptionTryCatch {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("a.txt");
            System.out.println("try后续代码不执行");
        } catch (FileNotFoundException e) {
            System.out.println("路径编写错误，请更正");
        }
        System.out.println("catch后续代码继续执行");
    }
}
