package com.department.controller;

import com.department.dto.EmployeeCreateDto;
import com.department.dto.EmployeeResponseDto;
import com.department.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("create")
    public void createEmployee(@RequestBody EmployeeCreateDto employeeCreateDto){
        employeeService.createEmployee(employeeCreateDto);
    }

    @PostMapping("create/bulk")
    public void createEmployee(@RequestBody List<EmployeeCreateDto> employeeCreateDtoList){
        employeeService.createEmployee(employeeCreateDtoList);
    }

    @GetMapping("{id}")
    public EmployeeResponseDto getEmployeeInfo(@PathVariable Long id){
        return employeeService.getEmployeeInfo(id);
    }

    @GetMapping()
    public List<EmployeeResponseDto> getEmployeesInfo(){
        return employeeService.getEmployeesInfo();
    }
}
