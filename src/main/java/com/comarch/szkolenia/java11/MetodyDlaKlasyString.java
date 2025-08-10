package com.comarch.szkolenia.java11;

public class MetodyDlaKlasyString {
    public static void main(String[] args) {
        String s = " ";

        if(s.isEmpty() || s.equals(" ") || s.equals("\t") || s.equals("\n")) {
            System.out.println("String jest pusty lub zawiera tylko białe znaki");
        } else {
            System.out.println("String nie jest pusty");
        }

        if(s.isBlank()) {
            System.out.println("String jest pusty lub zawiera tylko białe znaki (metoda isBlank)");
        } else {
            System.out.println("String nie jest pusty (metoda isBlank)");
        }

        String s2 = "    ABC    ";
        System.out.println("Leading stripped: '" + s2.stripLeading() + "'");
        System.out.println("Trailing stripped: '" + s2.stripTrailing() + "'");
        System.out.println("Stripped: '" + s2.strip() + "'");

        System.out.println(s2.repeat(4));

        String multilineString = "Linia1\nLinia2\nLinia3\nLinia4";
        System.out.println(multilineString);

        multilineString.lines().map(x -> "Linijka: " + x).forEach(System.out::println);

        String string = new StringBuilder(s2).reverse().toString();
        System.out.println("Odwrócony string: " + string);
    }
}
