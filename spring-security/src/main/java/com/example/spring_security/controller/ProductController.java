package com.example.spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_security.dto.AuthRequest;
import com.example.spring_security.service.JWTService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	JWTService jwtToken;
	
	@GetMapping("/details")
	public String getProductPage() {
		
		return "this is new product ponds";
	}
	@GetMapping("/welcome")
	public String getLoginPage() {
		
		return "welcome to product Home Page";
	}
	
	@GetMapping("/admin")
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public String getAdminPage() {
			
			return "welcome to @PreAuthorize";
		}
	
	
	@PostMapping("/authenticate")
	public String authenticateAndGettoken(@RequestBody AuthRequest authRequest) {
		return jwtToken.generateToken(authRequest.getUsername());
	}
}
