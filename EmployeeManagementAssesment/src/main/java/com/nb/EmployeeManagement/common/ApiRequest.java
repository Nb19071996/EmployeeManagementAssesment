package com.nb.EmployeeManagement.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequest<T> {

	private String requestId;
	private String source;
	private String authToken;

	private int page;
	private int size;

	private T payload;
}
