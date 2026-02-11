package com.department.mapper;

import com.department.dao.entity.EmployeeEntity;
import com.department.dto.DepartmentSimpleDto;
import com.department.dto.EmployeeCreateDto;
import com.department.dto.EmployeeResponseDto;
import com.department.projection.EmployeeDepartmentProjection;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeeMapper {

    public EmployeeEntity createDtoToEntity(EmployeeCreateDto employeeCreateDto){
        return EmployeeEntity.builder()
                .firstName(employeeCreateDto.getFirstName())
                .lastName(employeeCreateDto.getLastName())
                .age(employeeCreateDto.getAge())
                .salary(employeeCreateDto.getSalary())
                .build();
    }

    public List<EmployeeEntity> createDtoToEntity(List<EmployeeCreateDto> employeeCreateDtoList){
        List<EmployeeEntity> employeeList = new ArrayList<>();

        for(var e : employeeCreateDtoList){
            employeeList.add(createDtoToEntity(e));
        }
        return employeeList;
    }

    public EmployeeResponseDto projectionToResponseDto(List<EmployeeDepartmentProjection> projections){

        List<DepartmentSimpleDto> departments = projections
                .stream()
                .map(d -> new DepartmentSimpleDto(
                        d.getDepartmentName()
                ))
                .toList();

        return EmployeeResponseDto.builder()
                .firstName(projections.get(0).getFirstName())
                .lastName(projections.get(0).getLastName())
                .age(projections.get(0).getAge())
                .salary(projections.get(0).getSalary())
                .departments(departments)
                .build();
    }

}
