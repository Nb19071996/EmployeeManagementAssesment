package com.nb.EmployeeManagement.config;

import java.sql.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	private String SECRET = "nikita-secret-key";

	public String generateToken(String email) {
		return Jwts.builder().setSubject(email).setIssuedAt(new Date(0))
				.setExpiration(new Date(System.currentTimeMillis() + 86400000))
				.signWith(SignatureAlgorithm.HS256, SECRET).compact();
	}

	public String extractEmail(String token) {
		return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody().getSubject();
	}
}
