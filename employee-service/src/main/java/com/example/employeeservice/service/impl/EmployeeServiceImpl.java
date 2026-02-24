package com.example.employeeservice.service.impl;

import com.example.employeeservice.config.DepartmentClient;
import com.example.employeeservice.dto.DepartmentDto;
import com.example.employeeservice.dto.EmpDeptDTO;
import com.example.employeeservice.dto.EmployeeDto;
import com.example.employeeservice.entity.Employee;
import com.example.employeeservice.mapper.EmployeeMapper;
import com.example.employeeservice.repository.EmployeeRepository;
import com.example.employeeservice.service.EmployeeService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.AllArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private EmployeeRepository employeeRepository;

    private RestTemplate restTemplate;

    private WebClient webClient;

    private DepartmentClient departmentClient;


    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee saveDEmployee = employeeRepository.save(employee);
        EmployeeDto savedEmployeeDto = EmployeeMapper.mapToEmployeeDto(saveDEmployee);
        return savedEmployeeDto;
    }


    public EmployeeDto getEmployeeById(Long employeeId) {
        return EmployeeMapper.mapToEmployeeDto(employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found")));
    }

    //RESt template
   /* public EmpDeptDTO getEmployeeDeptDetails(Long employeeId){
        Employee employee  = employeeRepository.findById(employeeId).orElseThrow(() -> {
            throw  new RuntimeException("Employee not found");
        });

        ResponseEntity<DepartmentDto> responseEntity =  restTemplate.getForEntity("http://department-service/api/departments/" + employee.getDepartmentCode(), DepartmentDto.class);
        DepartmentDto departmentDto = responseEntity.getBody();
        EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee);
        EmpDeptDTO empDeptDTO = new EmpDeptDTO(employeeDto, departmentDto);
        return empDeptDTO;

//DepartmentDto dto =
//    restTemplate.getForObject(url, DepartmentDto.class);
    }*/

 /*   public EmpDeptDTO getEmployeeDeptDetails(Long employeeId){
        Employee employee  = employeeRepository.findById(employeeId).orElseThrow(() -> {
            throw  new RuntimeException("Employee not found");
        });

        DepartmentDto departmentDto =  webClient.get().uri("http://localhost:8080/api/departments/" + employee.getDepartmentCode())
                        .retrieve().bodyToMono(DepartmentDto.class).block();

        EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee);
        EmpDeptDTO empDeptDTO = new EmpDeptDTO(employeeDto, departmentDto);
        return empDeptDTO;

    }*/

    @Retry(name = "employee-service", fallbackMethod = "getDefaultDepartment")
    //@CircuitBreaker(name = "employee-service", fallbackMethod = "getDefaultDepartment")
    //FEIGN
 public EmpDeptDTO getEmployeeDeptDetails(Long employeeId){
     Employee employee  = employeeRepository.findById(employeeId).orElseThrow(() -> {
         throw  new RuntimeException("Employee not found");
     });

     DepartmentDto departmentDto = departmentClient.fetchDepartment(employee.getDepartmentCode());

     EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee);
     EmpDeptDTO empDeptDTO = new EmpDeptDTO(employeeDto, departmentDto);
     return empDeptDTO;

 }

 public EmpDeptDTO getDefaultDepartment(Long employeeId, Exception exception){
     Employee employee  = employeeRepository.findById(employeeId).orElseThrow(() -> {
         throw  new RuntimeException("Employee not found");
     });
        DepartmentDto departmentDto = new DepartmentDto();
        departmentDto.setDepartmentName("RD Department");
        departmentDto.setDepartmentCode("RD1001");
        departmentDto.setDepartmentDescription("Reaserch and Dev");
     EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee);
     EmpDeptDTO empDeptDTO = new EmpDeptDTO(employeeDto, departmentDto);
     return empDeptDTO;
 }


}
