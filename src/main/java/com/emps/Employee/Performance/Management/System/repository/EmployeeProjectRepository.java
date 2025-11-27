package com.emps.Employee.Performance.Management.System.repository;




import com.emps.Employee.Performance.Management.System.entity.EmployeeProject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, Long> {

    List<EmployeeProject> findByProjectId(Long projectId);

    List<EmployeeProject> findByEmployeeId(Long employeeId);
}
