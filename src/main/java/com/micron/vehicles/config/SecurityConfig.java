package com.micron.vehicles.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.micron.vehicles.repositorys.service.UserService;
import com.micron.vehicles.security.jwt.JWTService;
import com.micron.vehicles.security.jwt.JwtAuthFilter;

import jakarta.servlet.DispatcherType;

@Configuration
public class SecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http, JWTService jwtService, UserService userService)
			throws Exception {
		http
			.cors(Customizer.withDefaults())
			.csrf(csrf -> csrf.disable())
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(auth -> auth
				// O Security 6 tambem filtra o despacho para /error; sem isto, um 500 viraria 403.
				.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
				// Precisa vir antes de /{plateValue}/{renavam}, que tambem casa com /owner/{cpf}.
				.requestMatchers("/api/vehicles/owner/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/api/vehicles/{plateValue}/{renavam}").permitAll()
				.requestMatchers(HttpMethod.GET, "/api/models/{id}", "/api/models/find/{name}").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/users", "/api/users/auth").permitAll()
				// Todo o resto, inclusive /api/owners (expoe CPF), e restrito.
				.anyRequest().hasRole("ADMIN"))
			.addFilterBefore(new JwtAuthFilter(jwtService, userService), UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}
