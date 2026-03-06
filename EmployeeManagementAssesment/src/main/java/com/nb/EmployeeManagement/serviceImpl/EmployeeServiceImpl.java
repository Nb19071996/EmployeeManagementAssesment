package com.nb.EmployeeManagement.serviceImpl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.nb.EmployeeManagement.common.AppConstants;
import com.nb.EmployeeManagement.dto.EmployeeDTO;
import com.nb.EmployeeManagement.dto.EmployeeRequestDTO;
import com.nb.EmployeeManagement.entity.Department;
import com.nb.EmployeeManagement.entity.Employee;
import com.nb.EmployeeManagement.exception.ResourceNotFoundException;
import com.nb.EmployeeManagement.repository.DepartmentRepository;
import com.nb.EmployeeManagement.repository.EmployeeRepository;
import com.nb.EmployeeManagement.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final DepartmentRepository departmentRepository;

	@Override
	public List<EmployeeDTO> getAllEmployees() {
		log.info("Fetching all employees");
		return employeeRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Override
	public List<EmployeeDTO> getEmployeesByDepartment(Long deptId) {
		log.info("Fetching employees for department {}", deptId);

		departmentRepository.findById(deptId)
				.orElseThrow(() -> new ResourceNotFoundException(AppConstants.DEPT_NOT_FOUND + " " + deptId));

		return employeeRepository.findByDepartmentId(deptId).stream().map(this::convertToDTO)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional
	public EmployeeDTO addEmployee(Long deptId, EmployeeRequestDTO request) {

		log.info("Adding employee to department {}", deptId);

		Department dept = departmentRepository.findById(deptId)
				.orElseThrow(() -> new ResourceNotFoundException(AppConstants.DEPT_NOT_FOUND + " " + deptId));

		Employee employee = Employee.builder().name(request.getName()).email(request.getEmail())
				.position(request.getPosition()).salary(request.getSalary()).department(dept).build();

		Employee saved = employeeRepository.save(employee);

		log.info("Employee created with id {}", saved.getId());

		return convertToDTO(saved);
	}

	@Override
	@Transactional
	public EmployeeDTO updateEmployee(Long deptId, Long empId, EmployeeRequestDTO request) {

		log.info("Updating employee {} in department {}", empId, deptId);

		Department dept = departmentRepository.findById(deptId)
				.orElseThrow(() -> new ResourceNotFoundException(AppConstants.DEPT_NOT_FOUND + " " + deptId));

		Employee emp = employeeRepository.findById(empId)
				.orElseThrow(() -> new ResourceNotFoundException(AppConstants.EMPLOYEE_NOT_FOUND + " " + empId));

		// Check employee belongs to department
		if (!emp.getDepartment().getId().equals(deptId)) {
			throw new ResourceNotFoundException("Employee does not belong to department " + deptId);
		}

		emp.setName(request.getName());
		emp.setEmail(request.getEmail());
		emp.setPosition(request.getPosition());
		emp.setSalary(request.getSalary());

		Employee saved = employeeRepository.save(emp);

		log.info("Employee updated {}", saved.getId());

		return convertToDTO(saved);
	}

	@Override
	@Transactional
	public void deleteEmployee(Long deptId, Long empId) {

		log.info("Deleting employee {}", empId);

		Department dept = departmentRepository.findById(deptId)
				.orElseThrow(() -> new ResourceNotFoundException(AppConstants.DEPT_NOT_FOUND + " " + deptId));

		Employee emp = employeeRepository.findById(empId)
				.orElseThrow(() -> new ResourceNotFoundException(AppConstants.EMPLOYEE_NOT_FOUND + " " + empId));

		if (!emp.getDepartment().getId().equals(deptId)) {
			throw new ResourceNotFoundException("Employee does not belong to department " + deptId);
		}

		employeeRepository.deleteById(empId);
	}

	@Override
	public Map<String, List<EmployeeDTO>> groupEmployeesByDepartment() {

		log.info("Grouping employees by department");

		return employeeRepository.findAll().stream()
				.collect(Collectors.groupingBy(
						emp -> emp.getDepartment() != null ? emp.getDepartment().getName() : "No Department",
						Collectors.mapping(this::convertToDTO, Collectors.toList())));
	}

	private EmployeeDTO convertToDTO(Employee emp) {
		return EmployeeDTO.builder().id(emp.getId()).name(emp.getName()).email(emp.getEmail())
				.position(emp.getPosition()).salary(emp.getSalary()).build();
	}
}