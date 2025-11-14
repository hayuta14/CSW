package com.exam.csw.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateEmployeeDTO {
    
    @NotNull(message = "ID is required")
    private Long id;
    
    private String name;
    
    @Positive(message = "Salary must be positive")
    private Double salary;
    
    public UpdateEmployeeDTO() {
    }
    
    public UpdateEmployeeDTO(Long id, String name, Double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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

