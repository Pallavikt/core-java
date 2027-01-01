package com.xworkz.info;

import com.xworkz.info.dto.EmployeeDto;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeRunner {

    public static void main(String[] args) {
        List<EmployeeDto> employees = Arrays.asList(
                new EmployeeDto(1, "Pallavi", "Thammaiah", Gender.FEMALE, 21, 100000, 2026),
                new EmployeeDto(2, "Koushal", "Sharma", Gender.MALE, 22, 85000, 2025),
                new EmployeeDto(3, "Ananya", "Rao", Gender.FEMALE, 25, 120000, 2023),
                new EmployeeDto(4, "Rohan", "Verma", Gender.MALE, 28, 150000, 2021),
                new EmployeeDto(5, "Sneha", "Patel", Gender.FEMALE, 24, 95000, 2024),
                new EmployeeDto(6, "Vikram", "Nair", Gender.MALE, 31, 180000, 2019),
                new EmployeeDto(7, "Meera", "Krishnan", Gender.FEMALE, 27, 135000, 2022),
                new EmployeeDto(8, "Aditya", "Joshi", Gender.MALE, 23, 75000, 2026),
                new EmployeeDto(9, "Divya", "Menon", Gender.FEMALE, 29, 160000, 2020),
                new EmployeeDto(10, "Karthik", "Reddy", Gender.MALE, 26, 110000, 2023)
        );

        System.out.println("List of Female Employees");
        employees.stream().filter(employeeDto -> employeeDto.getGender().equals(Gender.FEMALE)).forEach(employeeDto -> System.out.println(employeeDto));

        System.out.println("\n List of Employees based on Salary");
        employees.stream().sorted(Comparator.comparing(EmployeeDto::getSalary)).forEach(employeeDto -> System.out.println(employeeDto));

        System.out.println("\n List of Employees based on salary in reverse order");
        employees.stream().sorted(Comparator.comparing(EmployeeDto::getSalary).reversed()).forEach(System.out::println);

        System.out.println("\n List of Employee with highest salary in male and female");
        employees.stream().collect(Collectors.groupingBy(EmployeeDto::getGender,
                        Collectors.maxBy(Comparator.comparing(EmployeeDto::getSalary)))).
                forEach((gender, emp) -> System.out.println(gender + ": " + emp.orElse(null)));

        System.out.println("\nNumber of employees present in each gender");
        employees.stream().collect(Collectors.groupingBy(
                        EmployeeDto::getGender, Collectors.counting()))
                .forEach((gender, count) -> System.out.println(gender + ": " + count));
    }
}
