package com.micron.vehicles.rest;

import java.net.URI;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.micron.vehicles.config.service.UserService;
import com.micron.vehicles.domain.ApplicationUser;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	private final PasswordEncoder passwordEncoder;
	
	@PostMapping
	public ResponseEntity<ApplicationUser> salvar(@RequestBody @Valid ApplicationUser user){
		String encryptedPassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(encryptedPassword);
		
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("{id}").
				buildAndExpand(userService.save(user).getId()).toUri();
		return ResponseEntity.created(uri).build();
	}
	
}
