package com.emps.Employee.Performance.Management.System.service.impl;



import com.emps.Employee.Performance.Management.System.dto.ProjectDto;
import com.emps.Employee.Performance.Management.System.dto.ProjectResponse;
import com.emps.Employee.Performance.Management.System.entity.Department;
import com.emps.Employee.Performance.Management.System.entity.Project;
import com.emps.Employee.Performance.Management.System.repository.DepartmentRepository;
import com.emps.Employee.Performance.Management.System.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final DepartmentRepository departmentRepository;

    // Create project under a department
// Create project under a department
    public ProjectResponse createProject(Long departmentId, ProjectDto projectDto) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        // Convert DTO → Entity
        Project project = new Project();
        project.setName(projectDto.getName());
        project.setStartDate(projectDto.getStartDate());
        project.setEndDate(projectDto.getEndDate());
        project.setDepartment(department);

        Project saved = projectRepository.save(project);

        // Build response
        return new ProjectResponse(
                "Project created successfully",
                saved.getId(),
                saved.getName(),
                saved.getStartDate(),
                saved.getEndDate(),
                saved.getDepartment().getName()
        );
    }



    // Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Get project by ID
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    // Get all projects under a department
    public List<Project> getProjectsByDepartment(Long departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        return projectRepository.findByDepartment(department);
    }

    // Update project
    public Project updateProject(Long projectId, Project updatedProject) {
        Project project = getProjectById(projectId);

        project.setName(updatedProject.getName());
        project.setStartDate(updatedProject.getStartDate());
        project.setEndDate(updatedProject.getEndDate());

        return projectRepository.save(project);
    }

    // Delete project
    public void deleteProject(Long projectId) {
        projectRepository.deleteById(projectId);
    }
}
