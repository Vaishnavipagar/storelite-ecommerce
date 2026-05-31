package com.storelite.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.storelite.entity.User;
import com.storelite.repository.UserRepository;
import com.storelite.util.JwtUtil;

@Service
public class UserService {
	   @Autowired
	    UserRepository repo;

	    @Autowired
	    PasswordEncoder passwordEncoder;

	    public User register(com.storelite.entity.User user) {

	        user.setPassword(
	            passwordEncoder.encode(user.getPassword())
	        );

	        user.setRole("USER");

	        return repo.save(user);
	    }
	        
	        public String login(String email, String password) {

	            User user = repo.findByEmail(email).orElse(null);

	            if(user != null &&
	               passwordEncoder.matches(password,
	               user.getPassword())) {

	                return JwtUtil.generateToken(email);
	            }

	            return "Invalid Email or Password";
	        }
	}


