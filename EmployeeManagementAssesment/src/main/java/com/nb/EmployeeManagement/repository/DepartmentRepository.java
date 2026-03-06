package com.nb.EmployeeManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nb.EmployeeManagement.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
