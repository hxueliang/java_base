package com.fp.b03stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


public class D03StreamMidMethod2 {
    public static void main(String[] args) {
        list2Stream();
    }

    private static void list2Stream() {
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四四");
        list.add("李四");
        list.add("李四四");
        list.add("王五");
        list.add("赵六");

        list.stream().filter(s -> s.length() == 2).forEach(s -> System.out.println(s));
        list.stream().filter(s -> s.startsWith("李")).forEach(s -> System.out.println(s));
        System.out.println();

        Stream.concat(
                list.stream().filter(s -> s.length() == 2),
                list.stream().filter(s -> s.startsWith("李"))
        ).forEach(s -> System.out.println(s));
    }
}
