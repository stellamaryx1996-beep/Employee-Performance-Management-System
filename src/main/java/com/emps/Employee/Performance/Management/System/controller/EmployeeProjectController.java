package com.emps.Employee.Performance.Management.System.controller;


import com.emps.Employee.Performance.Management.System.entity.EmployeeProject;

import com.emps.Employee.Performance.Management.System.service.impl.EmployeeProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee-projects")
@RequiredArgsConstructor
public class EmployeeProjectController {

    private final EmployeeProjectService employeeProjectService;

    @PostMapping("/assign")
    public EmployeeProject assignEmployeeToProject(
            @RequestParam Long employeeId,
            @RequestParam Long projectId,
            @RequestParam String role
    ) {
        return employeeProjectService.assignEmployeeToProject(employeeId, projectId, role);
    }

    @GetMapping("/project/{projectId}")
    public List<EmployeeProject> getEmployeesByProject(@PathVariable Long projectId) {
        return employeeProjectService.getEmployeesByProject(projectId);
    }


    @GetMapping("/employee/{employeeId}")
    public List<EmployeeProject> getProjectsByEmployee(@PathVariable Long employeeId) {
        return employeeProjectService.getProjectsByEmployee(employeeId);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployeeFromProject(@PathVariable Long id) {
        employeeProjectService.removeEmployeeFromProject(id);
        return "Employee removed from project successfully";
    }
}
