package com.xworkz.info;

import com.xworkz.info.dto.EmployeeDto;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeRunner {

    public static void main(String[] args) {
        List<EmployeeDto> employees = Arrays.asList(
                new EmployeeDto(1, "Pallavi", "Thammaiah", Gender.FEMALE, 21, "Engineering", "Bengaluru", 100000, 2026),
                new EmployeeDto(2, "Rohan", "Sharma", Gender.MALE, 26, "Finance", "Mumbai", 85000, 2023),
                new EmployeeDto(3, "Ananya", "Rao", Gender.FEMALE, 24, "Marketing", "Hyderabad", 72000, 2024),
                new EmployeeDto(4, "Karthik", "Nair", Gender.MALE, 29, "Engineering", "Bengaluru", 125000, 2021),
                new EmployeeDto(5, "Sneha", "Patel", Gender.FEMALE, 27, "Human Resources", "Ahmedabad", 68000, 2022),
                new EmployeeDto(6, "Vikram", "Desai", Gender.MALE, 32, "Operations", "Pune", 110000, 2020),
                new EmployeeDto(7, "Meera", "Kulkarni", Gender.FEMALE, 25, "Product", "Bengaluru", 92000, 2024),
                new EmployeeDto(8, "Aditya", "Verma", Gender.MALE, 23, "Engineering", "Delhi", 78000, 2025),
                new EmployeeDto(9, "Divya", "Menon", Gender.FEMALE, 30, "Finance", "Chennai", 115000, 2021),
                new EmployeeDto(10, "Siddharth", "Joshi", Gender.MALE, 28, "Sales", "Mumbai", 95000, 2022)
        );


        System.out.println("--List of all the Departments--");
        employees.stream().map(EmployeeDto::getDept).distinct().forEach(System.out::println);

        System.out.println("\nList of Female Employees");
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

       System.out.println("\n--Group of Employees by City--");
        employees.stream().collect(Collectors.groupingBy(EmployeeDto::getCity)).forEach((s, employeeDtos) -> System.out.println(s+": "+employeeDtos));

        System.out.println("\n--Group the Employees By Age--");
        employees.stream().collect(Collectors.groupingBy(EmployeeDto::getAge)).forEach((age, employeeDtos) -> System.out.println(age+":"+employeeDtos));

        System.out.println("\n--Count of Male and Female Employees present in each department--");
    }
}
