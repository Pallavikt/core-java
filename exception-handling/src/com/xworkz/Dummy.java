package com.xworkz;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Dummy {
    public static void main(String[] args) throws IOException {

        File file = new File("C:/Users/User/Downloads/text.txt");
        FileWriter writer = new FileWriter(file);
        writer.write("Hello!\n");
        writer.write("Welcome to Java");

        FileReader fileReader = new FileReader(file);
        fileReader.read();

        System.out.println("Succeesfull");
        writer.close();
    }
}
