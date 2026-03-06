package com.nb.EmployeeManagement.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nb.EmployeeManagement.dto.EmployeeDTO;
import com.nb.EmployeeManagement.dto.EmployeeRequestDTO;
import com.nb.EmployeeManagement.entity.Employee;

public interface EmployeeService {

	List<EmployeeDTO> getAllEmployees();

	List<EmployeeDTO> getEmployeesByDepartment(Long deptId);

	void deleteEmployee(Long deptId, Long empId);

	Map<String, List<EmployeeDTO>> groupEmployeesByDepartment();

	EmployeeDTO addEmployee(Long deptId, EmployeeRequestDTO request);

	EmployeeDTO updateEmployee(Long deptId, Long empId, EmployeeRequestDTO request);
}
