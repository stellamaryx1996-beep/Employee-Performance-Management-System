package com.emps.Employee.Performance.Management.System.repository;


import com.emps.Employee.Performance.Management.System.entity.Employee;
import com.emps.Employee.Performance.Management.System.entity.PerformanceReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {

    List<PerformanceReview> findByEmployeeAndReviewDate(Employee employee, LocalDate date);

    List<PerformanceReview> findTop3ByEmployeeOrderByReviewDateDesc(Employee employee);

    List<PerformanceReview> findByEmployeeId(Long employeeId);
}

