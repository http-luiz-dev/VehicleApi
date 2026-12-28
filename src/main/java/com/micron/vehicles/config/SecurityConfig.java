package com.micron.vehicles.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import com.micron.vehicles.repositorys.service.UserService;
import com.micron.vehicles.security.jwt.JWTService;
import com.micron.vehicles.security.jwt.JwtAuthFilter;

import jakarta.servlet.DispatcherType;

@Configuration
public class SecurityConfig{

	private final JWTService jwtService;

	private final UserService userService;

	public SecurityConfig(JWTService jwtService, @Lazy UserService userService) {
		this.jwtService = jwtService;
		this.userService = userService;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
		
	}

	@Bean
	public OncePerRequestFilter jwtFilter(){
		return new JwtAuthFilter(jwtService,  userService);
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		http
			.cors(Customizer.withDefaults())
			.csrf(csrf -> csrf.disable())
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(auth -> auth
				// O Security 6 tambem filtra o despacho para /error; sem isto, um 500 viraria 403.
				.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
				.requestMatchers("/api/vehicles/{plateValue}/{renavam}").permitAll()
				.requestMatchers("/api/vehicle/owner/{cpf}").permitAll()
				.requestMatchers("/api/vehicles/**").hasRole("ADMIN")
				.requestMatchers("/api/plates/**").hasRole("ADMIN")
				.requestMatchers("/api/models/{id}").permitAll()
				.requestMatchers("/api/models/find/{name}").permitAll()
				.requestMatchers("/api/models/**").hasRole("ADMIN")
				.requestMatchers("/api/owners/**").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.POST, "/api/users").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/users/auth").permitAll()
				.anyRequest().hasRole("ADMIN"))
			.addFilterBefore(this.jwtFilter(), UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
	


	
}
