package com.comarch.szkolenia.java14;

public class PatternMatching {
    public static void main(String[] args) {
        Object o = metoda();
        if(o instanceof String) {
            String s = (String) o;
            System.out.println(s.length());
        }

        if(o instanceof String s) {
            System.out.println(s.length());
        }
    }


    public static Object metoda() {
        return "ABC";
    }
}
