package com.hariom.trackledger.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hariom.trackledger.model.LoginRequest;
import com.hariom.trackledger.model.LoginResponse;
import com.hariom.trackledger.model.User;
import com.hariom.trackledger.repository.UserRepository;


@Service
public class AuthService {
		private UserRepository repository;

		public AuthService(UserRepository repository) {
			this.repository = repository;
		}
		
		public String register(User user)
		{
			
			if(repository.existsByUsername(user.getUsername()))
			{
				return "username already exists";
			}
			if(repository.existsByEmail(user.getEmail()))
			{
				return "email already exists";
			}
			
		      user.setRole("USER");
		      repository.save(user);
		      
			return "registeration successfull";
			
		}
		
		public LoginResponse login(String username,String password)
		{
			
			Optional<User>optionalUser= repository.findByUsername(username);
			if(optionalUser.isEmpty())
			{
				 return new LoginResponse("FAIL", null);
			}
			
			User user = optionalUser.get();
			if(user.getPassword().equals(password)==false)
			{
				 return new LoginResponse("FAIL", null);
			}
			
			
		    return new LoginResponse("SUCCESS", user.getRole());
		}
		
}
