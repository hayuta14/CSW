package com.exam.csw.controller;

import com.exam.csw.dto.CreateEmployeeDTO;
import com.exam.csw.dto.EmployeeDTO;
import com.exam.csw.dto.UpdateEmployeeDTO;
import com.exam.csw.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getEmployees() {
        List<EmployeeDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    
    @PostMapping
    public ResponseEntity<EmployeeDTO> addEmployees(@Valid @RequestBody CreateEmployeeDTO createEmployeeDTO) {
        EmployeeDTO savedEmployee = employeeService.addEmployee(createEmployeeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }
    
    @PutMapping
    public ResponseEntity<EmployeeDTO> updateEmployee(@Valid @RequestBody UpdateEmployeeDTO updateEmployeeDTO) {
        try {
            EmployeeDTO updatedEmployee = employeeService.updateEmployee(updateEmployeeDTO);
            return ResponseEntity.ok(updatedEmployee);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

