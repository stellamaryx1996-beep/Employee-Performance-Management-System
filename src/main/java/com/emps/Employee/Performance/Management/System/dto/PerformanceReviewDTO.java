package com.emps.Employee.Performance.Management.System.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PerformanceReviewDTO {
    private Long id;
    private LocalDate reviewDate;
    private Integer score;
    private String reviewComments;
}