package com.nb.EmployeeManagement.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

import lombok.Data;

@Data
public class EmployeeRequestDTO {

	@NotBlank(message = "Name required")
	private String name;

	@Email(message = "Invalid email")
	private String email;

	@NotBlank(message = "Position required")
	private String position;

	@Positive(message = "Salary must be positive")
	private double salary;
}
