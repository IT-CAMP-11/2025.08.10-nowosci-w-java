package com.comarch.szkolenia.java10;

public class Var {
    public static void main(String[] args) {
        var s = "ABC";

        s = "XYZ";

        String x = "ABC";

        var y = metoda();

        System.out.println(y);
    }

    public static float metoda() {
        return 42.1F;
    }
}
