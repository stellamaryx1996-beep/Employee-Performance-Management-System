package com.emps.Employee.Performance.Management.System.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ProjectResponse {

    private String message;
    private Long id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private String departmentName;

}
