package com.xworkz.info.dto;

import com.xworkz.info.Gender;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

    private int empId;
    private String firstName;
    private String lastName;
    private Gender gender;
    private int age;
    private String dept;
    private String city;
    private double salary;
    private int joiningYear;
}
