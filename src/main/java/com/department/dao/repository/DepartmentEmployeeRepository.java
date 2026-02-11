package com.department.dao.repository;

import com.department.dao.entity.DepartmentEmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentEmployeeRepository extends JpaRepository<DepartmentEmployeeEntity, Long> {
}
