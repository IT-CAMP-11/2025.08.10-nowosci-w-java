package com.comarch.szkolenia.java9;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MetodyFabrykujace {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list);

        List<Integer> list2 = List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
        System.out.println(list2);
        //list2.add(6);
        //list2.remove(3);

        Set<Integer> set = Set.of(1,2,3,4,5);

        metoda("x",1,2);
        metoda("x",1,2,3,4);
        metoda("x",1,2,3,4,5,6);
        metoda("x" ,2);

        metoda("x", 1, 2,3,4, 5,6,7);

        Map<String, String> map = Map.of("key1", "value1", "key2", "value2");
        System.out.println(map);

        Map<String, String> map2 = Map.ofEntries(
                Map.entry("key1", "value1"),
                Map.entry("key2", "value2"),
                Map.entry("key3", "value3"),
                Map.entry("key4", "value4"),
                Map.entry("key5", "value5"),
                Map.entry("key6", "value6"),
                Map.entry("key7", "value7"),
                Map.entry("key8", "value8"),
                Map.entry("key9", "value9"),
                Map.entry("key10", "value10"),
                Map.entry("key11", "value11"),
                Map.entry("key12", "value12"),
                Map.entry("key13", "value13"),
                Map.entry("key14", "value14"),
                Map.entry("key15", "value15")
        );

        System.out.println(map2);
    }

    public static void metoda(String x, int y, int... args) {
        for(int arg : args) {
            System.out.println(arg);
        }
    }
}
