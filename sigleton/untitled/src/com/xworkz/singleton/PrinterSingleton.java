package com.xworkz.singleton;

public class PrinterSingleton {

    private static PrinterSingleton instance;

    public PrinterSingleton(){
        System.out.println("created PrinterSingleton");
    }

    public static PrinterSingleton getInstance(){
        if (instance == null){
            instance = new PrinterSingleton();
        }
        return instance;
    }

    public static void main(String[] args) {
        PrinterSingleton printerSingleton = new PrinterSingleton();
        PrinterSingleton printerSingleton1 = new PrinterSingleton();

        System.out.println(printerSingleton1 == printerSingleton);
    }
}
