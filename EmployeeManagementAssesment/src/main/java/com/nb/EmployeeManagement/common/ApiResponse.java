package com.nb.EmployeeManagement.common;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

	private String status;
	private String message;
	private T data;
	private String error;
	private LocalDateTime timestamp;

	public static <T> ApiResponse<T> success(T data) {
		return ApiResponse.<T>builder()
				.status("SUCCESS")
				.message("Request Successful")
				.data(data)
				.timestamp(LocalDateTime.now())
				.build();
	}

	public static <T> ApiResponse<T> failure(String error, String message) {
	    return ApiResponse.<T>builder()
	            .status("FAILURE")
	            .error(error)
	            .message(message)
	            .timestamp(LocalDateTime.now())
	            .build();
	}

}