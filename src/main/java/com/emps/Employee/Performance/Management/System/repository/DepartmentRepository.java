package com.emps.Employee.Performance.Management.System.repository;



import com.emps.Employee.Performance.Management.System.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    List<Department> findByNameIn(List<String> names);
}
