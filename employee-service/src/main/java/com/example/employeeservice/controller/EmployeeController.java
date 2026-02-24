package com.example.employeeservice.controller;

import com.example.employeeservice.dto.EmpDeptDTO;
import com.example.employeeservice.dto.EmployeeDto;
import com.example.employeeservice.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/employees")
@AllArgsConstructor
public class EmployeeController {

    private EmployeeService employeeService;

    // Build Save Employee REST API
    @PostMapping
    public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto savedEmployee = employeeService.saveEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<EmpDeptDTO> fetchEmployeeDepartmentDetails(@PathVariable Long id){
       EmpDeptDTO empDeptDTO =  employeeService.getEmployeeDeptDetails(id);
       return new ResponseEntity<>(empDeptDTO, HttpStatus.OK);
    }


}
