package com.amazon.service;



import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.amazon.model.User;
import com.amazon.model.UserLoginDto;
import com.amazon.repositories.UserRepository;
import com.amazon.security.JwtUtil;

@Service
public class UserService {
	@Autowired
	private  UserRepository userRepository;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	
	@Autowired
	public AuthenticationManager authManager;
	
	 LocalDateTime currentDateTime = LocalDateTime.now();  
    public User registerUser(User user) {
    	user.setCreated_at(currentDateTime);
    	user.setPassword(new  BCryptPasswordEncoder().encode(user.getPassword()));
    	return userRepository.save(user);
    }
   
    
    public User createUser(String email, String rawPassword,String subscription) {
    	User user=new User();
    	user.setEmail(email);
    	user.setPassword(rawPassword);
    	user.setSubscription(subscription);
    	user.setCreated_at(LocalDateTime.now());
    	
    	return user;
    }


    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }


	public boolean verify(UserLoginDto user) {
	Authentication auth=authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword()));
	
	if(auth.isAuthenticated()) {
//		return jwtUtil.generateToken(user.getEmail());
		return true;
	}
	else
//		return "Failed";
		return false;
	}
    
  

	
}
