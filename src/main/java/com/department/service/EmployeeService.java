package com.department.service;

import com.department.dto.EmployeeCreateDto;
import com.department.dto.EmployeeResponseDto;

import java.util.List;

public interface EmployeeService {
    void createEmployee(EmployeeCreateDto employeeCreateDto);
    void createEmployee(List<EmployeeCreateDto> employeeCreateDtoList);
    EmployeeResponseDto getEmployeeInfo(Long id);
    List<EmployeeResponseDto> getEmployeesInfo();
}
