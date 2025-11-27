package com.emps.Employee.Performance.Management.System.service.impl;


import com.emps.Employee.Performance.Management.System.dto.*;
import com.emps.Employee.Performance.Management.System.entity.Employee;
import com.emps.Employee.Performance.Management.System.entity.PerformanceReview;
import com.emps.Employee.Performance.Management.System.repository.DepartmentRepository;
import com.emps.Employee.Performance.Management.System.repository.EmployeeRepository;
import com.emps.Employee.Performance.Management.System.repository.PerformanceReviewRepository;
import com.emps.Employee.Performance.Management.System.repository.ProjectRepository;
import com.emps.Employee.Performance.Management.System.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final ProjectRepository projectRepository;
    private final PerformanceReviewRepository performanceReviewRepository;

    @Override
    public EmployeeResponse saveEmployee(Employee employee) {

        Employee saved = employeeRepository.save(employee);

        return new EmployeeResponse(
                "Employee created successfully",
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getDepartment() != null ? saved.getDepartment().getName() : null,
                saved.getManager() != null ? saved.getManager().getName() : null,
                saved.getDateOfJoining() != null ? saved.getDateOfJoining().toString() : null,
                saved.getSalary()
        );
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = getEmployeeById(id);

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());
        existing.setDateOfJoining(employee.getDateOfJoining());
        existing.setManager(employee.getManager());

        return employeeRepository.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeDTO> filterEmployees(
            LocalDate reviewDate,
            Integer score,
            List<String> departmentNames,
            List<String> projectNames
    ) {

        List<Employee> employees = employeeRepository.findAll();

        // Filter by departments
        if (departmentNames != null && !departmentNames.isEmpty()) {
            employees = employees.stream()
                    .filter(e -> departmentNames.contains(e.getDepartment().getName()))
                    .collect(Collectors.toList());
        }

        // Filter by project names
        if (projectNames != null && !projectNames.isEmpty()) {
            employees = employees.stream()
                    .filter(e -> e.getEmployeeProjects().stream()
                            .anyMatch(p -> projectNames.contains(p.getProject().getName())))
                    .collect(Collectors.toList());
        }

        // Filter by performance review date & score
        Map<Long, List<PerformanceReview>> filteredReviewsMap = new HashMap<>();

        if (reviewDate != null && score != null) {
            employees = employees.stream()
                    .filter(e -> {
                        List<PerformanceReview> matched = e.getPerformanceReviews().stream()
                                .filter(r -> r.getReviewDate().isEqual(reviewDate)
                                        && r.getScore() == score)
                                .collect(Collectors.toList());

                        if (!matched.isEmpty()) {
                            filteredReviewsMap.put(e.getId(), matched); // Save matched reviews only
                        }

                        return !matched.isEmpty();
                    })
                    .collect(Collectors.toList());
        }

        // Convert to DTO using filtered reviews
        return employees.stream()
                .map(e -> convertToFilteredDTO(e, filteredReviewsMap.get(e.getId())))
                .collect(Collectors.toList());
    }



    @Override
    public EmployeeDetailsResponse getEmployeeDetails(Long id) {

        Employee emp = getEmployeeById(id);

        List<PerformanceReview> top3 =
                performanceReviewRepository.findTop3ByEmployeeOrderByReviewDateDesc(emp);

        emp.setPerformanceReviews(top3);

        return convertToEmployeeDetailsResponse(emp);
    }

    private EmployeeDetailsResponse convertToEmployeeDetailsResponse(Employee e) {

        EmployeeDetailsResponse dto = new EmployeeDetailsResponse();

        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setEmail(e.getEmail());
        dto.setDateOfJoining(e.getDateOfJoining());
        dto.setSalary(e.getSalary());

        // Department
        DepartmentDTO deptDto = new DepartmentDTO();
        deptDto.setId(e.getDepartment().getId());
        deptDto.setName(e.getDepartment().getName());
        deptDto.setBudget(e.getDepartment().getBudget());
        dto.setDepartment(deptDto);


        if (e.getManager() != null) {
            ManagerDTO m = new ManagerDTO();
            m.setId(e.getManager().getId());
            dto.setManager(m);
        }

        List<PerformanceReviewDTO> reviewDTOs = e.getPerformanceReviews()
                .stream()
                .map(r -> {
                    PerformanceReviewDTO rr = new PerformanceReviewDTO();
                    rr.setId(r.getId());
                    rr.setReviewDate(r.getReviewDate());
                    rr.setScore(r.getScore());
                    rr.setReviewComments(r.getReviewComments());
                    return rr;
                }).toList();

        dto.setRecentReviews(reviewDTOs);


        List<ProjectAssignmentDTO> projectDTOs = e.getEmployeeProjects()
                .stream()
                .map(ep -> {
                    ProjectAssignmentDTO p = new ProjectAssignmentDTO();
                    p.setProjectId(ep.getProject().getId());
                    p.setProjectName(ep.getProject().getName());
                    p.setAssignedDate(ep.getAssignedDate());
                    p.setRole(ep.getRole());
                    return p;
                }).toList();

        dto.setProjects(projectDTOs);

        return dto;
    }



    private EmployeeDTO convertToFilteredDTO(Employee e, List<PerformanceReview> filteredReviews) {
        EmployeeDTO dto = new EmployeeDTO();

        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setEmail(e.getEmail());
        dto.setDepartment(e.getDepartment().getName());

        // Set projects
        dto.setProjects(
                e.getEmployeeProjects()
                        .stream()
                        .map(p -> p.getProject().getName())
                        .toList()
        );

        // Set only matched reviews
        dto.setReviews(
                filteredReviews.stream()
                        .map(r -> new PerformanceReviewDTO(
                                r.getId(),
                                r.getReviewDate(),
                                r.getScore(),
                                r.getReviewComments()
                        ))
                        .toList()
        );

        return dto;
    }


}
