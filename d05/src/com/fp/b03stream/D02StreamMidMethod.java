package com.fp.b03stream;

import java.util.ArrayList;
import java.util.List;


public class D02StreamMidMethod {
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

        // 过滤
        System.out.println("========过滤========");
        list.stream().filter(e -> e.length() == 2).forEach(e -> System.out.println(e));

        // 限制
        System.out.println("========限制========");
        list.stream().limit(2).forEach(e -> System.out.println(e));

        // 跳过
        System.out.println("========跳过========");
        list.stream().skip(2).forEach(e -> System.out.println(e));

        // 去重
        System.out.println("========去重========");
        list.stream().distinct().forEach(e -> System.out.println(e));

        // 排序
        System.out.println("========排序========");
        list.stream().sorted((e1, e2) -> e2.length() - e1.length()).forEach(e -> System.out.println(e));
    }
}
