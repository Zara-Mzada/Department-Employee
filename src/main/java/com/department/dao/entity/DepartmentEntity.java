package com.department.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "department")
@Entity
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String departmentName;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "department")
    List<DepartmentEmployeeEntity> enrollments = new ArrayList<>();

    public DepartmentEntity(String departmentName) {
        this.departmentName = departmentName;
    }
}
