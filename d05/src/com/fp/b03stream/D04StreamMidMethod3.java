package com.fp.b03stream;

import java.util.ArrayList;
import java.util.List;


public class D04StreamMidMethod3 {
    public static void main(String[] args) {
        list2StreamMap();
        System.out.println();

        list2StreamFlatMap();
    }

    private static void list2StreamMap() {
        List<String> list = new ArrayList<>();
        list.add("123");
        list.add("456");
        list.add("789");
        list.add("111");
        list.add("222");
        list.add("333");

        // 将List中的字符串转换为整数并输出
        list.stream().map(e -> Integer.parseInt(e)).forEach(e -> System.out.println(e));

    }

    private static void list2StreamFlatMap() {
        List<List<Integer>> list = new ArrayList<>();
        list.add(List.of(1, 2, 3));
        list.add(List.of(4, 5, 60));
        list.add(List.of(6, 7, 8, 9));

        // 通过flatMap将多层List转换为单层List，并输出最大值
        Integer max = list.stream()
                .flatMap(e -> e.stream())
                .max(Integer::compare).get();
        System.out.println(max);
    }
}
