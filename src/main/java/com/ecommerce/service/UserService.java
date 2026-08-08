package com.ecommerce.service;


import org.springframework.security.crypto.password.PasswordEncoder;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import com.ecommerce.entity.User;
	import com.ecommerce.repository.UserRepository;

	@Service
	public class UserService {
		@Autowired
		private JwtService jwtService;
	    @Autowired
	    private UserRepository userRepository;

	    @Autowired
	    private PasswordEncoder passwordEncoder;

	    public User registerUser(User user) {
	        user.setPassword(passwordEncoder.encode(
	        		user.getPassword()));
	        user.setRole("USER");
	        return userRepository.save(user);
	    } 
	    public String loginUser(String email, String password) {

	        User user = userRepository.findByEmail(email)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        if (!passwordEncoder.matches(password, user.getPassword())) {
	            throw new RuntimeException("Invalid password");
	        }

	        return jwtService.generateToken(user.getEmail());
	    }
	        
	    }
	


