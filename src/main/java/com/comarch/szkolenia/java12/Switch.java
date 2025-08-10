package com.comarch.szkolenia.java12;

public class Switch {
    public static void main(String[] args) {
        int x = 1;

        /*switch (x) {
            case 1:
                System.out.println("to jest 1");
                break;
            case 2:
                System.out.println("tto jest 2");
                break;
            case 3:
                System.out.println("to jest 3");
                break;
            default:
                System.out.println("to jest cos innego");
                break;
        }*/

        switch (x) {
            case 1 -> System.out.println("to jest 1");
            case 2 -> System.out.println("to jest 2");
            case 3 -> System.out.println("to jest 3");
            default -> System.out.println("to jest cos innego");
        }

        int miesiac = 4;

        String stringMiesiac = switch (miesiac) {
            case 1 -> "styczen";
            case 2 -> "luty";
            case 3 -> "marzec";
            case 4 -> "kwiecien";
            case 5 -> "maj";
            case 6 -> "czerwiec";
            case 7 -> "lipiec";
            case 8 -> "sierpien";
            case 9 -> "wrzesien";
            case 10 -> "pazdziernik";
            case 11 -> "listopad";
            case 12 -> "grudzien";
            default -> "niepoprawny numer miesiaca";
        };


        System.out.println(stringMiesiac);

        Cos cos = Cos.A;

        int z = switch (cos) {
            case A -> 1;
            case B -> 2;
            case C -> 3;
            default -> 0;
        };
    }
}
