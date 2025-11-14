package com.exam.csw.service;

import com.exam.csw.dto.CreateEmployeeDTO;
import com.exam.csw.dto.EmployeeDTO;
import com.exam.csw.dto.UpdateEmployeeDTO;

import java.util.List;

public interface EmployeeService {
    List<EmployeeDTO> getAllEmployees();
    EmployeeDTO addEmployee(CreateEmployeeDTO createEmployeeDTO);
    EmployeeDTO updateEmployee(UpdateEmployeeDTO updateEmployeeDTO);
}

