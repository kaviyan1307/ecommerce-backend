package com.ecommerce.configuration;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ecommerce.security.JwtFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

      
        http
        .cors(cors -> {})
        .csrf(csrf -> csrf.disable())
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

            	    .requestMatchers("/users/register", "/users/login").permitAll()
            	    .requestMatchers(
            	    	    "/users/register",
            	    	    "/users/login",
            	    	    "/v3/api-docs/**",
            	    	    "/swagger-ui/**",
            	    	    "/swagger-ui.html",
            	    	    "/swagger-resources/**",
            	    	    "/webjars/**"
            	    	).permitAll()
            	    // Public APIs
            	    .requestMatchers("/products", "/products/**").permitAll()

            	    // Admin APIs
            	    .requestMatchers("/admin/**").hasRole("ADMIN")

            	    // User APIs
            	    .requestMatchers("/cart/**", "/orders/**", "/users/profile")
            	    .hasAnyRole("USER", "ADMIN")

            	    .anyRequest().authenticated()
            	)
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}