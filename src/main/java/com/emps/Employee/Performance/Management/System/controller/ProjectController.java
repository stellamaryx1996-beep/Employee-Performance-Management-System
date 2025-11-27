package com.emps.Employee.Performance.Management.System.controller;


import com.emps.Employee.Performance.Management.System.dto.ProjectDto;
import com.emps.Employee.Performance.Management.System.dto.ProjectResponse;
import com.emps.Employee.Performance.Management.System.entity.Project;

import com.emps.Employee.Performance.Management.System.service.impl.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping("/department/{departmentId}")
    public ResponseEntity<ProjectResponse> createProject(
            @PathVariable Long departmentId,
            @RequestBody ProjectDto project
    ) {
        ProjectResponse response = projectService.createProject(departmentId, project);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }

    @GetMapping("/department/{departmentId}")
    public List<Project> getProjectsByDepartment(@PathVariable Long departmentId) {
        return projectService.getProjectsByDepartment(departmentId);
    }

    @PutMapping("/{projectId}")
    public Project updateProject(
            @PathVariable Long projectId,
            @RequestBody Project updatedProject
    ) {
        return projectService.updateProject(projectId, updatedProject);
    }

    @DeleteMapping("/{projectId}")
    public String deleteProject(@PathVariable Long projectId) {
        projectService.deleteProject(projectId);
        return "Project with id " + projectId + " deleted successfully!";
    }
}
