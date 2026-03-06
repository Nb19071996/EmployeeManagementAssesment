package com.nb.EmployeeManagement.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nb.EmployeeManagement.common.AppConstants;
import com.nb.EmployeeManagement.dto.DepartmentDTO;
import com.nb.EmployeeManagement.entity.Department;
import com.nb.EmployeeManagement.exception.ResourceNotFoundException;
import com.nb.EmployeeManagement.repository.DepartmentRepository;
import com.nb.EmployeeManagement.service.DepartmentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRepository departmentRepository;

	@Override
	public List<DepartmentDTO> getAllDepartments() {

		log.info("Fetching all departments");

		return departmentRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	private DepartmentDTO convertToDTO(Department dept) {
		return DepartmentDTO.builder().id(dept.getId()).name(dept.getName()).location(dept.getLocation()).build();
	}
}
