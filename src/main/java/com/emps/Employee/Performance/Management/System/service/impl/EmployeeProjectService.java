package com.emps.Employee.Performance.Management.System.service.impl;



import com.emps.Employee.Performance.Management.System.entity.Employee;
import com.emps.Employee.Performance.Management.System.entity.EmployeeProject;
import com.emps.Employee.Performance.Management.System.entity.Project;
import com.emps.Employee.Performance.Management.System.repository.EmployeeProjectRepository;
import com.emps.Employee.Performance.Management.System.repository.EmployeeRepository;
import com.emps.Employee.Performance.Management.System.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeProjectService {

    private final EmployeeProjectRepository employeeProjectRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;

    public EmployeeProject assignEmployeeToProject(Long employeeId, Long projectId, String role) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

        EmployeeProject ep = new EmployeeProject();
        ep.setEmployee(employee);
        ep.setProject(project);
        ep.setRole(role);
        ep.setAssignedDate(LocalDate.now());

        return employeeProjectRepository.save(ep);
    }

    public List<EmployeeProject> getEmployeesByProject(Long projectId) {
        return employeeProjectRepository.findByProjectId(projectId);
    }

    public List<EmployeeProject> getProjectsByEmployee(Long employeeId) {
        return employeeProjectRepository.findByEmployeeId(employeeId);
    }

    public void removeEmployeeFromProject(Long employeeProjectId) {
        employeeProjectRepository.deleteById(employeeProjectId);
    }
}
