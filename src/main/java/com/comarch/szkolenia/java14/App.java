package com.comarch.szkolenia.java14;

public class App {
    public static void main(String[] args) {
        ImmutableCar immutableCar = new ImmutableCar("Toyota", "Corolla", 2020);
        System.out.println(immutableCar.getBrand());
        System.out.println(immutableCar.getModel());
        System.out.println(immutableCar.getYear());

        RecordCar recordCar = new RecordCar("Toyota", "Corolla", 2020);
        System.out.println(recordCar.brand());
        System.out.println(recordCar.model());
        System.out.println(recordCar.year());

        recordCar.dzikaMetoda();
    }
}
