package com.exam.csw.service;

import com.exam.csw.dto.CreateEmployeeDTO;
import com.exam.csw.dto.EmployeeDTO;
import com.exam.csw.dto.UpdateEmployeeDTO;
import com.exam.csw.model.Employee;
import com.exam.csw.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Override
    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public EmployeeDTO addEmployee(CreateEmployeeDTO createEmployeeDTO) {
        Employee employee = new Employee();
        employee.setName(createEmployeeDTO.getName());
        employee.setSalary(createEmployeeDTO.getSalary());
        
        Employee savedEmployee = employeeRepository.save(employee);
        return convertToDTO(savedEmployee);
    }
    
    @Override
    public EmployeeDTO updateEmployee(UpdateEmployeeDTO updateEmployeeDTO) {
        Employee existingEmployee = employeeRepository.findById(updateEmployeeDTO.getId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + updateEmployeeDTO.getId()));
        
        if (updateEmployeeDTO.getName() != null && !updateEmployeeDTO.getName().trim().isEmpty()) {
            existingEmployee.setName(updateEmployeeDTO.getName());
        }
        if (updateEmployeeDTO.getSalary() != null) {
            existingEmployee.setSalary(updateEmployeeDTO.getSalary());
        }
        
        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        return convertToDTO(updatedEmployee);
    }
    
    private EmployeeDTO convertToDTO(Employee employee) {
        return new EmployeeDTO(
                employee.getId(),
                employee.getName(),
                employee.getSalary()
        );
    }
}

