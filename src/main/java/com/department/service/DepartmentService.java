package com.department.service;

import com.department.dto.DepartmentCreateDto;
import com.department.dto.DepartmentResponseDto;

import java.util.List;

public interface DepartmentService {
    void createDepartment(DepartmentCreateDto departmentCreateDto);
    void createDepartment(List<DepartmentCreateDto> departmentCreateDtoList);
    void addEmployee(Long id, Long empId);

    List<DepartmentResponseDto> getDepartmentsInfo();
}
