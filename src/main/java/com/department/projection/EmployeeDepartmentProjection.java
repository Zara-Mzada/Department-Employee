package com.department.projection;

public interface EmployeeDepartmentProjection {
    Long getEmployeeId();
    String getFirstName();
    String getLastName();
    Integer getAge();
    Double getSalary();

    String getDepartmentName();
}
