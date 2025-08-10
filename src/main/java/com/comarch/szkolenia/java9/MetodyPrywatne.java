package com.comarch.szkolenia.java9;

public interface MetodyPrywatne {
    void m1();
    void m2();

    default void m3() {
        System.out.println("Metoda domyślna m3");
        m4();
        m5();
        m6();
    }

    private void m4() {
        System.out.println("Cos tam");
    }

    private void m5() {
        System.out.println("Cos innego");
    }

    private void m6() {
        System.out.println("Jakies rzeczy");
    }
}
