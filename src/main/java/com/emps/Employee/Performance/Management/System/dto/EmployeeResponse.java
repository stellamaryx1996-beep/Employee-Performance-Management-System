package com.emps.Employee.Performance.Management.System.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeResponse {
    private String message;
    private Long id;
    private String name;
    private String email;
    private String departmentName;
    private String managerName;
    private String dateOfJoining;
    private Double salary;
}

