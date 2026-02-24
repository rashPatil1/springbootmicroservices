package com.example.employeeservice.config;

import com.example.employeeservice.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "department-service")
public interface DepartmentClient {

    @GetMapping("/api/departments/{department-code}")
    DepartmentDto fetchDepartment(@PathVariable("department-code") String departmentCode);

}
