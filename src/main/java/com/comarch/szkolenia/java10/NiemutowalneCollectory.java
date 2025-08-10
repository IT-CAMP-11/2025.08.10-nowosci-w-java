package com.comarch.szkolenia.java10;

import java.util.List;
import java.util.stream.Collectors;

public class NiemutowalneCollectory {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        List<Integer> collect = list.stream().collect(Collectors.toUnmodifiableList());

        //collect.add(10);
    }
}
