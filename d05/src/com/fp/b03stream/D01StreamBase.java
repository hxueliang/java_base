package com.fp.b03stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/*
    Stream：是一个接口，里面有很多非静态方法
    获取Stream对象：
        集合转Stream：
            Stream<String> stream = 集合名.stream()
        数组转Stream：
            Stream<String> stream = Arrays.stream(数组名);
    使用Stream对象：
        中间操作：
            过滤：filter
            映射：map
        终结操作：
            遍历：forEach
            收集：count

 */
public class D01StreamBase {
    public static void main(String[] args) {
        list2Stream();
        array2Stream();
    }

    private static void list2Stream() {
        // 集合转Stream
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王五");

        Stream<String> stream = list.stream();
        stream.forEach(e -> System.out.println(e));

        Stream<String> stream2 = list.stream();
        System.out.println(stream2.count());
    }

    private static void array2Stream() {
        // 数组转Stream
        String[] names = {"张三", "李四", "王五"};
        Stream<String> stream = Arrays.stream(names);
    }
}
