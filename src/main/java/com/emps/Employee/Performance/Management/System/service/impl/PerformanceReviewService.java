package com.emps.Employee.Performance.Management.System.service.impl;

import com.emps.Employee.Performance.Management.System.entity.Employee;
import com.emps.Employee.Performance.Management.System.entity.PerformanceReview;
import com.emps.Employee.Performance.Management.System.repository.EmployeeRepository;
import com.emps.Employee.Performance.Management.System.repository.PerformanceReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PerformanceReviewService {

    private final PerformanceReviewRepository performanceReviewRepository;
    private final EmployeeRepository employeeRepository;

    public PerformanceReview createReview(Long employeeId, Integer score, String comments) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + employeeId));

        PerformanceReview review = new PerformanceReview();
        review.setEmployee(employee);
        review.setScore(score);
        review.setReviewComments(comments);
        review.setReviewDate(LocalDate.now());

        return performanceReviewRepository.save(review);
    }

    public List<PerformanceReview> getReviewsByEmployee(Long employeeId) {
        return performanceReviewRepository.findByEmployeeId(employeeId);
    }

    public List<PerformanceReview> getAllReviews() {
        return performanceReviewRepository.findAll();
    }

    public PerformanceReview updateReview(Long reviewId, Integer score, String comments) {

        PerformanceReview review = performanceReviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found with ID: " + reviewId));

        review.setScore(score);
        review.setReviewComments(comments);

        return performanceReviewRepository.save(review);
    }

    public void deleteReview(Long reviewId) {
        performanceReviewRepository.deleteById(reviewId);
    }
}

