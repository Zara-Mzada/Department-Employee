package com.department.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeSimpleDto {
    private String firstName;
    private String lastName;
    private Integer age;
    private Double salary;
}
