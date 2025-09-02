package com.amazon.controller;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.model.User;
import com.amazon.model.UserLoginDto;
import com.amazon.repositories.UserRepository;
import com.amazon.security.JwtUtil;
import com.amazon.service.UserService;
//import com.example.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@RestController
//@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private  UserService userService ;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	 
	 @PostMapping("/register")
	 public User signUp(@RequestBody User user) {
		 
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userService.registerUser(user);
	 }
	 
	 @GetMapping("/csrf")
	 public CsrfToken getCsrf(HttpServletRequest req) {
		 return (CsrfToken) req.getAttribute("_csrf");
	 }
	 
	 @PostMapping("/user/login")
	 public ResponseEntity<String> login(@RequestBody UserLoginDto loginRequest) {
	        String email = loginRequest.getEmail();
	        String password = loginRequest.getPassword();

	        // Validate credentials
	        boolean isValid = userService.verify(loginRequest);

	        if (isValid) {
	            String token = jwtUtil.generateToken(email);
	         // Log the token to verify it's being generated correctly
	            System.out.println("Generated Token: " + token);
	            
	            // Set the 'Authorization' header with the token
	            HttpHeaders headers = new HttpHeaders();
	           
	            headers.set(HttpHeaders.AUTHORIZATION, "Bearer " + token);
	            return ResponseEntity.ok().headers(headers) // Add the token to the Authorization header
	                    .body(token); // Return JWT token
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	        }
	     
	        
	    }
	
	 @GetMapping
	 public CsrfToken csrf(HttpServletRequest req) {
		 return (CsrfToken) req.getAttribute("_csrf");
	 }
	 
	
	 
	  @CrossOrigin(origins = "http://localhost:3000")
	 @PostMapping("/hello")
	 public ResponseEntity<?> hello() {
		 System.out.println("REQUESTED SUCCESSFULLY");
		  return ResponseEntity.ok("Hello");
	 }
	 
	 @GetMapping("/home")
	
	 public String home() {
		 return "Hey , ";
	 }

}
