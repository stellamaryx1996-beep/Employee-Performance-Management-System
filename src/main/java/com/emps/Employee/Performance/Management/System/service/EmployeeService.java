package com.emps.Employee.Performance.Management.System.service;



import com.emps.Employee.Performance.Management.System.dto.EmployeeDTO;
import com.emps.Employee.Performance.Management.System.dto.EmployeeDetailsResponse;
import com.emps.Employee.Performance.Management.System.dto.EmployeeResponse;
import com.emps.Employee.Performance.Management.System.entity.Employee;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeService {

    EmployeeResponse saveEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    List<Employee> getAllEmployees();

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

    // Task Filters
    List<EmployeeDTO> filterEmployees(
            LocalDate reviewDate,
            Integer score,
            List<String> departmentNames,
            List<String> projectNames
    );

    EmployeeDetailsResponse getEmployeeDetails(Long id);
}
