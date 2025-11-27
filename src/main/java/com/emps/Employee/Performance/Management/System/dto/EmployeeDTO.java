package com.emps.Employee.Performance.Management.System.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class EmployeeDTO {
    private Long id;
    private String name;
    private String email;
    private String department;
    private List<String> projects;
    private List<PerformanceReviewDTO> reviews;
}