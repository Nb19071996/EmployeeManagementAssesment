package com.nb.EmployeeManagement.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DepartmentDTO {

	private Long id;
	private String name;
	private String location;
	private List<EmployeeDTO> employees;

}
