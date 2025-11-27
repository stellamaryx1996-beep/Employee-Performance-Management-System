package com.emps.Employee.Performance.Management.System.controller;


import com.emps.Employee.Performance.Management.System.dto.EmployeeDTO;
import com.emps.Employee.Performance.Management.System.dto.EmployeeDetailsResponse;
import com.emps.Employee.Performance.Management.System.dto.EmployeeResponse;
import com.emps.Employee.Performance.Management.System.entity.Employee;
import com.emps.Employee.Performance.Management.System.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeResponse> saveEmployee(@RequestBody Employee employee) {
        EmployeeResponse response = employeeService.saveEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping
    public List<Employee> getAll() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee update(
            @PathVariable Long id,
            @RequestBody Employee employee
    ) {
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }


    @GetMapping("/filter")
    public List<EmployeeDTO> filterEmployees(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate reviewDate,

            @RequestParam(required = false)
            Integer score,

            @RequestParam(required = false)
            List<String> departments,

            @RequestParam(required = false)
            List<String> projects
    ) {
        return employeeService.filterEmployees(reviewDate, score, departments, projects);
    }


    @GetMapping("/details/{id}")
    public EmployeeDetailsResponse getDetails(@PathVariable Long id) {
        return employeeService.getEmployeeDetails(id);
    }
}

