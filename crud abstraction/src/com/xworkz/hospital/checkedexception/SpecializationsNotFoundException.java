package com.xworkz.hospital.checkedexception;

public class SpecializationsNotFoundException extends Exception{

    public SpecializationsNotFoundException(String errorMessage){
        super(errorMessage);
    }
}
