package com.emps.Employee.Performance.Management.System.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProjectAssignmentDTO {
    private Long projectId;
    private String projectName;
    private LocalDate assignedDate;
    private String role;
}
