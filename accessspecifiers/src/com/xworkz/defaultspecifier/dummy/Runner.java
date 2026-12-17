package com.xworkz.defaultspecifier.dummy;

import com.xworkz.defaultspecifier.Dummy;

public class Runner {

    public static void main(String[] args) {

        Dummy dummy = new Dummy();
        System.out.println(dummy.i); // default specifier can not be accessed outside the package
    }
}
