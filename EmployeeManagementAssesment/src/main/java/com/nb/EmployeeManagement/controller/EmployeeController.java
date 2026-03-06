package com.nb.EmployeeManagement.controller;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nb.EmployeeManagement.common.ApiResponse;
import com.nb.EmployeeManagement.dto.EmployeeDTO;
import com.nb.EmployeeManagement.dto.EmployeeRequestDTO;
import com.nb.EmployeeManagement.exception.ResourceNotFoundException;
import com.nb.EmployeeManagement.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {

	private final EmployeeService employeeService;

	@GetMapping("/getAllEmployees")
	public ApiResponse<List<EmployeeDTO>> getAllEmployees() {

		log.info("GET /api/getAllEmployees");
		List<EmployeeDTO> empList = employeeService.getAllEmployees();
		if (empList.isEmpty()) {
			throw new ResourceNotFoundException("No employees found");
		}
		return ApiResponse.success(empList);
	}

	@GetMapping("/departments/{deptId}/getEmployeesByDept")
	public ApiResponse<List<EmployeeDTO>> getEmployeesByDept(@PathVariable Long deptId) {

		log.info("GET employees by department {}", deptId);

		return ApiResponse.success(employeeService.getEmployeesByDepartment(deptId));
	}

	@PostMapping("/departments/{deptId}/addEmployees")
	public ApiResponse<EmployeeDTO> addEmployee(@PathVariable Long deptId,
			@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {

		log.info("POST employee for dept {}", deptId);

		return ApiResponse.success(employeeService.addEmployee(deptId, employeeRequestDTO));
	}

	@PutMapping("/departments/{deptId}/updateEmployees/{empId}")
	public ApiResponse<EmployeeDTO> updateEmployee(@PathVariable Long deptId, @PathVariable Long empId,
			@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {

		log.info("PUT employee {}", empId);

		return ApiResponse.success(employeeService.updateEmployee(deptId, empId, employeeRequestDTO));
	}

	@DeleteMapping("/departments/{deptId}/deleteEmployees/{empId}")
	public ApiResponse<String> deleteEmployee(@PathVariable Long deptId, @PathVariable Long empId) {

		log.info("DELETE employee {}", empId);

		employeeService.deleteEmployee(deptId, empId);

		return ApiResponse.success("Employee Deleted Successfully");
	}

	@GetMapping("/groupByDepartment")
	public ApiResponse<Map<String, List<EmployeeDTO>>> groupEmployeesByDepartment() {

		log.info("GET /api/employees/group-by-department");

		Map<String, List<EmployeeDTO>> groupedEmployees = employeeService.groupEmployeesByDepartment();

		return ApiResponse.success(groupedEmployees);
	}
}
