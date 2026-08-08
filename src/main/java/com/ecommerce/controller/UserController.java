
	
	package com.ecommerce.controller;
	import jakarta.validation.Valid;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;
	import com.ecommerce.dto.LoginRequest;
	import com.ecommerce.entity.User;
	import com.ecommerce.service.UserService;

	@RestController
	@RequestMapping("/users")
	public class UserController {

	    @Autowired
	    private UserService userService;

	    @PostMapping("/register")
	    public User registerUser(@Valid @RequestBody User user) {
	        return userService.registerUser(user);
	    }
	    @PostMapping("/login")
	    public String login(@RequestBody LoginRequest request) {
	        return userService.loginUser(
	                request.getEmail(),
	                request.getPassword()
	        );
	    }
	    @GetMapping("/profile")
	    public String profile() {
	        return "Welcome! JWT Authentication Success";
	    }
	    
	}


