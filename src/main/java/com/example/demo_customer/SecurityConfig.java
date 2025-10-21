package com.example.demo_customer;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
public class SecurityConfig {
	
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		http
		  .authorizeHttpRequests(auth->auth
				  .requestMatchers("/public/**").permitAll()
				  .anyRequest().authenticated())
		  .oauth2ResourceServer(Customizer.withDefaults());
		
	return	http.build();
	}

}
