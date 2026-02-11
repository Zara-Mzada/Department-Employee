package com.department.controller;

import com.department.dto.DepartmentCreateDto;
import com.department.dto.DepartmentResponseDto;
import com.department.service.Impl.DepartmentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/department")
public class DepartmentController {
    private final DepartmentServiceImpl departmentService;

    @PostMapping("create")
    public void createDepartment(@RequestBody DepartmentCreateDto departmentCreateDto){
        departmentService.createDepartment(departmentCreateDto);
    }

    @PostMapping("create/bulk")
    public void createDepartment(@RequestBody List<DepartmentCreateDto> departmentCreateDtoList){
        departmentService.createDepartment(departmentCreateDtoList);
    }

    @PostMapping("add/{id}/{empId}")
    public void addEmployee(@PathVariable Long id, @PathVariable Long empId){
        departmentService.addEmployee(id, empId);
    }

    @GetMapping()
    public List<DepartmentResponseDto> getDepartmentsInfo(){
        return departmentService.getDepartmentsInfo();
    }
}
