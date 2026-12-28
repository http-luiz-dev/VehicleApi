package com.micron.vehicles.rest;

import java.net.URI;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.micron.vehicles.domain.ApplicationUser;
import com.micron.vehicles.domain.dto.CredentialsDTO;
import com.micron.vehicles.domain.dto.TokenDTO;
import com.micron.vehicles.repositorys.service.UserService;
import com.micron.vehicles.security.jwt.JWTService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	private final PasswordEncoder passwordEncoder;
	private final JWTService jwtService;

	@GetMapping("/{id}")
	public ResponseEntity<ApplicationUser> getById(@PathVariable Long id){
		return ResponseEntity.ok().body(userService.findById(id));
	}

	@GetMapping
	public ResponseEntity<List<ApplicationUser>> findAll(){
		return ResponseEntity.ok().body(userService.findAll());
	}

	@PostMapping
	public ResponseEntity<ApplicationUser> save(@RequestBody @Valid ApplicationUser user, HttpServletRequest request){
		if(user.isAdmin() && !request.isUserInRole("ADMIN")) {
			throw new AccessDeniedException("Only an admin can register another admin");
		}
		String encryptedPassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(encryptedPassword);

		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").
				buildAndExpand(userService.save(user).getId()).toUri();
		return ResponseEntity.created(uri).build();
	}

	@PostMapping("/auth")
	public ResponseEntity<TokenDTO> authenticate(@RequestBody CredentialsDTO credentials){
		ApplicationUser user = ApplicationUser.builder()
				.login(credentials.getLogin())
				.password(credentials.getPassword())
				.build();
		 userService.authenticate(user);
		String token = jwtService.generateToken(user);

		return ResponseEntity.ok().body(new TokenDTO(user.getLogin(), token));

	}

}
