package com.nb.EmployeeManagement.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nb.EmployeeManagement.config.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

	  @Autowired
	    private JwtUtil jwtUtil;

	    @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody Map<String,String> req) {

	        String email = req.get("email");
	        String password = req.get("password");

	        if("admin@gmail.com".equals(email) && "1234".equals(password)) {

	            String token = jwtUtil.generateToken(email);
	            
	            System.out.println("token "+token);
	            Map<String,Object> res = new HashMap<>();
	            res.put("status", "success");
	            res.put("token", token);

	            return ResponseEntity.ok(res);
	        }

	        return ResponseEntity.status(401).body("Invalid credentials");
	    }
}
