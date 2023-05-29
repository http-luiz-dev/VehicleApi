package com.micron.vehicles.config.service;

import javax.transaction.Transactional;

import com.micron.vehicles.domain.ApplicationUser;
import com.micron.vehicles.exception.ObjectNotFoundException;
import com.micron.vehicles.exception.PasswordNotValidException;
import com.micron.vehicles.exception.PasswordNotValidException;
import com.micron.vehicles.exception.UsernamePersitedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.micron.vehicles.repositorys.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.support.AbstractPlatformTransactionManager;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService{


	private final PasswordEncoder encoder;

	private final UserRepository repository;	
	
	@Transactional
	public ApplicationUser save(ApplicationUser user) {
		if(repository.findByLogin(user.getLogin()) != null){
			throw new UsernamePersitedException("User of login: " + user.getLogin() + "already registered");
		}
		return repository.save(user);
	}

	public ApplicationUser findById(Long id) {
		return repository.findById(id).orElseThrow( () -> new ObjectNotFoundException("User of id: " + id + "not found"));
	}

	public List<ApplicationUser> findAll(){
		return repository.findAll();
	}

	public UserDetails authenticate(ApplicationUser user){
		UserDetails details = loadUserByUsername(user.getLogin());
		boolean passwordMatches = encoder.matches(user.getPassword(), details.getPassword());
		if(passwordMatches){

			return details;

		}

			throw new PasswordNotValidException("Password invalid");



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
