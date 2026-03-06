package com.nb.EmployeeManagement.controller;

import java.util.List;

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
import com.nb.EmployeeManagement.common.AppConstants;
import com.nb.EmployeeManagement.dto.DepartmentDTO;
import com.nb.EmployeeManagement.dto.EmployeeDTO;
import com.nb.EmployeeManagement.dto.EmployeeRequestDTO;
import com.nb.EmployeeManagement.entity.Department;
import com.nb.EmployeeManagement.service.DepartmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor

public class DepartmentController {

	private final DepartmentService departmentService;

    @GetMapping("/getAllDepartments")
    public ApiResponse<List<DepartmentDTO>> getAll() {
        return ApiResponse.success(
                departmentService.getAllDepartments());
    }

   
}
