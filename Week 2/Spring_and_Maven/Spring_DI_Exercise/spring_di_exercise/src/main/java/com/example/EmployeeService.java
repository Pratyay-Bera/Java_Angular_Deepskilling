package com.example;

public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public void setEmployeeRepository(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void display() {
        System.out.println("Employee Service Object Created");
        employeeRepository.display();
    }
}