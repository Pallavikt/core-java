package com.xworkz.singleton;

public class PrinterSingleton {
    private static PrinterSingleton instance;

    private PrinterSingleton() {
        System.out.println("created PrinterSingleton");
    }

    public static PrinterSingleton getInstance() {
        if (instance == null) {
            instance = new PrinterSingleton();
        }
        return instance;
    }

    public static void main(String[] args) {
        PrinterSingleton printerSingleton = PrinterSingleton.getInstance();
        PrinterSingleton printerSingleton1 = PrinterSingleton.getInstance();
        System.out.println(printerSingleton == printerSingleton1); // true
    }
}
