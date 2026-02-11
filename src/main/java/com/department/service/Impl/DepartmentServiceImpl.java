package com.department.service.Impl;

import com.department.dao.entity.DepartmentEmployeeEntity;
import com.department.dao.entity.DepartmentEntity;
import com.department.dao.entity.EmployeeEntity;
import com.department.dao.repository.DepartmentEmployeeRepository;
import com.department.dao.repository.DepartmentRepository;
import com.department.dao.repository.EmployeeRepository;
import com.department.dto.DepartmentCreateDto;
import com.department.dto.DepartmentResponseDto;
import com.department.dto.EmployeeResponseDto;
import com.department.dto.EmployeeSimpleDto;
import com.department.mapper.DepartmentMapper;
import com.department.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final DepartmentEmployeeRepository departmentEmployeeRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public void createDepartment(DepartmentCreateDto departmentCreateDto) {
        departmentRepository.save(
                departmentMapper.createDtoToEntity(departmentCreateDto)
        );
    }

    @Override
    public void createDepartment(List<DepartmentCreateDto> departmentCreateDtoList) {
        departmentRepository.saveAll(departmentMapper.createDtoToEntity(departmentCreateDtoList));
    }

    @Override
    public void addEmployee(Long id, Long empId) {
        DepartmentEntity dep = departmentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Department not found"));

        EmployeeEntity empl = employeeRepository.findById(empId)
                .orElseThrow(()-> new RuntimeException("Employee not found"));

        departmentEmployeeRepository.save(DepartmentEmployeeEntity.builder()
                        .employee(empl)
                        .department(dep)
                        .build()
        );
    }

    @Override
    public List<DepartmentResponseDto> getDepartmentsInfo() {
        var depEntityList = departmentRepository.findAll();

        return mapper(depEntityList);
    }

    private DepartmentResponseDto getDep(DepartmentEntity e){
        return new DepartmentResponseDto(e.getDepartmentName(),e.getEnrollments().stream().map((es) -> getEmpSimple(es.getEmployee()) ).toList());
    }
    private EmployeeSimpleDto getEmpSimple(EmployeeEntity e){
        return new EmployeeSimpleDto(e.getFirstName(),e.getLastName(),e.getAge(),e.getSalary());
    }

    private List<DepartmentResponseDto> mapper(List<DepartmentEntity> departmentEntityList) {

        List<DepartmentResponseDto> result = new ArrayList<>();

        for (var d : departmentEntityList) {
            result.add(getDep(d));
        }

        return result;
    }
}
