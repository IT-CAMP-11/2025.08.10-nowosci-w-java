package com.comarch.szkolenia.java14;

public record RecordCar(String brand, String model, int year) {
    public void dzikaMetoda() throws InterruptedException {
        System.out.println("Działa dzika metoda w RecordCar");
        System.out.println(this.brand);
    }
}
