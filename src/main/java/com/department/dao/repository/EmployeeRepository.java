package com.department.dao.repository;

import com.department.dao.entity.EmployeeEntity;
import com.department.dto.EmployeeResponseDto;
import com.department.projection.EmployeeDepartmentProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

    @Query(
            value = "SELECT e.first_name, e.last_name, e.age, e.salary, d.department_name FROM employee as e\n" +
                    "INNER JOIN public.department_employee de on e.id = de.employee_id\n" +
                    "INNER JOIN public.department d on d.id = de.department_id\n" +
                    "WHERE e.id = :id",
            nativeQuery = true
    )
    List<EmployeeDepartmentProjection> findEmployeeInfoById(Long id);

    @Query(
            value = "SELECT  e.id as employeeId, e.first_name, e.last_name, e.age, e.salary, d.department_name FROM employee as e\n" +
                    "INNER JOIN public.department_employee de on e.id = de.employee_id\n" +
                    "INNER JOIN public.department d on d.id = de.department_id",
            nativeQuery = true
    )
    List<EmployeeDepartmentProjection> getAllEmployeesInfo();
}
