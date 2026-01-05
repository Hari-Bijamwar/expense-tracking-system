package com.hariom.trackledger.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hariom.trackledger.model.LoginRequest;
import com.hariom.trackledger.model.LoginResponse;
import com.hariom.trackledger.model.User;
import com.hariom.trackledger.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService=authService;
	}
	
	
	
	@PostMapping("/register")
	public String register(@RequestBody User user)
	{	
		 System.out.println("====== REGISTER REQUEST RECEIVED ======");
	        System.out.println("Full Name : " + user.getFullname());
	        System.out.println("Username  : " + user.getUsername());
	        System.out.println("Email     : " + user.getEmail());
	        System.out.println("Password  : " + user.getPassword());
	        System.out.println("Role      : " + user.getRole());
	        System.out.println("ID        : " + user.getId());
	        System.out.println("======================================");

	        return authService.register(user);
	}
	
	
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest loginRequest )
	{
		System.out.println("UserName : " +loginRequest.getUsername());
		System.out.println("Password : "+ loginRequest.getPassword());
		 return authService.login(loginRequest.getUsername(),loginRequest.getPassword());
	}
	
	
	

}
