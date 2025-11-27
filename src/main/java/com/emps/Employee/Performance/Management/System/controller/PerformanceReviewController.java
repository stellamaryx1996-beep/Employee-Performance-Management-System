package com.emps.Employee.Performance.Management.System.controller;


import com.emps.Employee.Performance.Management.System.entity.PerformanceReview;
import com.emps.Employee.Performance.Management.System.service.impl.PerformanceReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class PerformanceReviewController {

    private final PerformanceReviewService performanceReviewService;

    @PostMapping("/create")
    public PerformanceReview createReview(
            @RequestParam Long employeeId,
            @RequestParam Integer score,
            @RequestParam String comments
    ) {
        return performanceReviewService.createReview(employeeId, score, comments);
    }

    @GetMapping("/employee/{employeeId}")
    public List<PerformanceReview> getReviewsByEmployee(@PathVariable Long employeeId) {
        return performanceReviewService.getReviewsByEmployee(employeeId);
    }

    @GetMapping("/")
    public List<PerformanceReview> getAllReviews() {
        return performanceReviewService.getAllReviews();
    }

    @PutMapping("/{reviewId}")
    public PerformanceReview updateReview(
            @PathVariable Long reviewId,
            @RequestParam Integer score,
            @RequestParam String comments
    ) {
        return performanceReviewService.updateReview(reviewId, score, comments);
    }

    @DeleteMapping("/{reviewId}")
    public String deleteReview(@PathVariable Long reviewId) {
        performanceReviewService.deleteReview(reviewId);
        return "Review deleted successfully";
    }
}
