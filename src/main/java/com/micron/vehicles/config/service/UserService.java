package com.micron.vehicles.config.service;

import javax.transaction.Transactional;

import com.micron.vehicles.domain.ApplicationUser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.micron.vehicles.repositorys.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService{

	private final UserRepository repository;	
	
	@Transactional
	public ApplicationUser save(ApplicationUser user) {
		return repository.save(user);
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
	ApplicationUser user = repository.findByLogin(username)
		.orElseThrow(() -> new UsernameNotFoundException("Username not found"));
	
	String[] roles = user.isAdmin() ? new String[] {"ADMIN", "USER"}: new String[]{"USER"};

	return User.builder()
			.username(user.getLogin())
			.password(user.getPassword())
			.roles(roles)
			.build();
	}
	
}
