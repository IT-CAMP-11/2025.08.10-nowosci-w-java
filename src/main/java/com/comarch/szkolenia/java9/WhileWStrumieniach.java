package com.comarch.szkolenia.java9;

import java.util.List;

public class WhileWStrumieniach {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,5,6,7,8,9);

        List<Integer> list2 = list.stream()
                .dropWhile(x -> x < 3)
                .takeWhile(x -> x < 7)
                .toList();

        System.out.println(list2);
    }
}
