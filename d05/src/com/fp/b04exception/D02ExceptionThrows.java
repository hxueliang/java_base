package com.fp.b04exception;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class D02ExceptionThrows {
    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fis = new FileInputStream("a.txt");
    }
}
