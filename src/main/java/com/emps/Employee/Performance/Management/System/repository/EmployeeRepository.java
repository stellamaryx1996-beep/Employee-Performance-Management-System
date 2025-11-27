package com.emps.Employee.Performance.Management.System.repository;



import com.emps.Employee.Performance.Management.System.entity.Department;
import com.emps.Employee.Performance.Management.System.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartmentIn(List<Department> departments);

    Optional<Employee> findByEmail(String email);
}
