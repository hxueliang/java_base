package com.fp.b03stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/*
    Stream 转 List 或 Array

    为什么需要将 Stream 转换为 List 或 Array？
        stream流只能筛选数据，不能添加数据
 */
public class D05Stream2List {
    public static void main(String[] args) {
        stream2List();
        System.out.println();

        stream2Array();
        System.out.println();
    }

    private static void stream2List() {
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四四");
        list.add("李四");
        list.add("李四四");
        list.add("王五");
        list.add("赵六");

        // 高版本：过滤出长度小于等于2的字符串
        List<String> names = list.stream().filter(s -> s.length() <= 2).toList();
        System.out.println(names);

        // 低版本：过滤出长度小于等于2的字符串
        List<String> name2 = list.stream().filter(s -> s.length() <= 2).collect(Collectors.toList());
        System.out.println(name2);
    }

    private static void stream2Array() {
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四四");
        list.add("李四");
        list.add("李四四");
        list.add("王五");
        list.add("赵六");

        // 高版本：过滤出长度小于等于2的字符串
        Object[] array = list.stream().filter(s -> s.length() <= 2).toArray();
        System.out.println(array.toString());
    }
}
