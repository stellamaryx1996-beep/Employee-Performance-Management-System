package com.emps.Employee.Performance.Management.System.repository;



import com.emps.Employee.Performance.Management.System.entity.Department;
import com.emps.Employee.Performance.Management.System.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByNameIn(List<String> names);

    List<Project> findByDepartment(Department department);
}
