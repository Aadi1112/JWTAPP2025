package com.aadiandjava.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aadiandjava.UserRepository;
import com.aadiandjava.entity.User;

@RestController
public class UserRestController {

	@Autowired
	UserRepository repository;
	
	@Autowired
	BCryptPasswordEncoder encoder;
	
	@PostMapping("/save")
	public ResponseEntity<?> createUser(@RequestBody User user)
	{
		user.setPassword(encoder.encode(user.getPassword()));
		user.setRole("USER");
		User saveduser = repository.save(user);
		
		return new ResponseEntity<>(saveduser,HttpStatus.CREATED);
	}
}
