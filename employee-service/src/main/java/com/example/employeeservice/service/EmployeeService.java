package com.example.employeeservice.service;

import com.example.employeeservice.dto.EmpDeptDTO;
import com.example.employeeservice.dto.EmployeeDto;

public interface EmployeeService {
    EmployeeDto saveEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long employeeId);

    EmpDeptDTO getEmployeeDeptDetails(Long employeeId);
}
