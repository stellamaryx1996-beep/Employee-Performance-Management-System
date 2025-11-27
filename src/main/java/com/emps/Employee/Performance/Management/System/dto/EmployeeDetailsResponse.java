package com.emps.Employee.Performance.Management.System.dto;



import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class EmployeeDetailsResponse {

    private Long id;
    private String name;
    private String email;
    private LocalDate dateOfJoining;
    private Double salary;

    private DepartmentDTO department;
    private ManagerDTO manager;

    private List<PerformanceReviewDTO> recentReviews;
    private List<ProjectAssignmentDTO> projects;
}
