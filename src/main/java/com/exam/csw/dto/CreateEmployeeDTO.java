package com.exam.csw.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateEmployeeDTO {
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    private Double salary;
    
    public CreateEmployeeDTO() {
    }
    
    public CreateEmployeeDTO(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Double getSalary() {
        return salary;
    }
    
    public void setSalary(Double salary) {
        this.salary = salary;
    }
}

