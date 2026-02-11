package com.department.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDto {
    private String firstName;
    private String lastName;
    private Integer age;
    private Double salary;
    private List<DepartmentSimpleDto> departments;
}
