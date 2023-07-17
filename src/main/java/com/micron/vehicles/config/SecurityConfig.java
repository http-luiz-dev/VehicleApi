package com.micron.vehicles.config;

import com.micron.vehicles.config.service.UserService;
import com.micron.vehicles.security.jwt.JWTService;
import com.micron.vehicles.security.jwt.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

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
		.hasRole("ADMIN")
		.and()
				.sessionManagement()
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				.and()
				.addFilterBefore( this.jwtFilter(), UsernamePasswordAuthenticationFilter.class )
		;

		return http.build();
	}
	


	
}
