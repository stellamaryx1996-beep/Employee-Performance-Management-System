package com.emps.Employee.Performance.Management.System.service.impl;

import com.emps.Employee.Performance.Management.System.dto.DepartmentDTO;
import com.emps.Employee.Performance.Management.System.entity.Department;
import com.emps.Employee.Performance.Management.System.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentDTO createDepartment(Department department) {
        Department dmp= departmentRepository.save(department);
        DepartmentDTO departmentDTO =  new DepartmentDTO();
        departmentDTO.setId(dmp.getId());
        departmentDTO.setName(dmp.getName());
        departmentDTO.setBudget(dmp.getBudget());
        return departmentDTO;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    public Department updateDepartment(Long id, Department updatedDept) {
        Department department = getDepartmentById(id);

        department.setName(updatedDept.getName());
        department.setBudget(updatedDept.getBudget());

        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }
}
