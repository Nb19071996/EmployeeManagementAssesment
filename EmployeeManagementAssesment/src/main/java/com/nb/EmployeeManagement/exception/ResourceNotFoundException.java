package com.nb.EmployeeManagement.exception;

public class ResourceNotFoundException extends RuntimeException {

	private String message;

	public ResourceNotFoundException(String message) {
		super(message);
		this.message = message;
	}

	public ResourceNotFoundException() {
	}

	@Override
	public String getMessage() {
		return message;
	}
}
