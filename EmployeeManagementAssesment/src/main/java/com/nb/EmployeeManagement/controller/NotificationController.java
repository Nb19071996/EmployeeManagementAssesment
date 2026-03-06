package com.nb.EmployeeManagement.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notify")
public class NotificationController {

	@GetMapping("/test")
	public Map<String, String> sendNotification() {
		Map<String, String> response = new HashMap<>();
		response.put("title", "Hello Nikita");
		response.put("message", "This is notification from Spring Boot");
		return response;
	}
}
