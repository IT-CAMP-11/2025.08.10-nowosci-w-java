package com.comarch.szkolenia.java10;

import java.util.List;

public class KopiowanieKolekcji {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5);

        List<Integer> copy = List.copyOf(list);

        System.out.println(copy);


        List<User> user = List.of(new User(), new User());

        System.out.println(user);

        List<User> userCopy = List.copyOf(user);

        //userCopy.add(new User());

        System.out.println(userCopy);
    }
}
