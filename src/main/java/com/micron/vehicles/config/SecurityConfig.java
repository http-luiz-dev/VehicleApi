package com.micron.vehicles.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig{
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
		
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		http.csrf()
		.disable()
		.authorizeHttpRequests()
		.antMatchers("/api/vehicles/**")
			.hasRole("ADMIN")
		.antMatchers("/api/vehicles/{plateValue}/{renavam}")
			.permitAll()
		.antMatchers("/api/plates/**")
			.hasRole("ADMIN")
		.antMatchers("/api/models/**")
			.hasRole("ADMIN")
		.antMatchers("/api/owners/**")
			.hasAnyRole("USER", "ADMIN")
		.antMatchers(HttpMethod.POST, "/api/users")
			.permitAll()
			.anyRequest()
			
		.authenticated()
		
		.and()
		.httpBasic();
		
		return http.build();
	}
	


	
}
