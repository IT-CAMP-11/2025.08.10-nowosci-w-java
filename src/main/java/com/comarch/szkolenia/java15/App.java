package com.comarch.szkolenia.java15;

public class App {
    public static void main(String[] args) {
        SuperDziecko superDziecko = new SuperDziecko();
        Dziecko2 dziecko2 = superDziecko;
        Dziecko1 dziecko1 = new Dziecko1();

        KlasaZapieczetowana klasaZapieczetowana = new Dziecko1();
    }
}
