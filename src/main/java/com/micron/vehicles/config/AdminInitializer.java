package com.micron.vehicles.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.micron.vehicles.domain.ApplicationUser;
import com.micron.vehicles.repositorys.UserRepository;

/**
 * Cria o primeiro administrador a partir de ADMIN_LOGIN e ADMIN_PASSWORD, ja que o
 * cadastro publico nao aceita admin. Nao altera um usuario que ja exista.
 */
@Component
public class AdminInitializer implements ApplicationRunner {

	private final UserRepository repository;
	private final PasswordEncoder encoder;
	private final String login;
	private final String password;

	public AdminInitializer(UserRepository repository, PasswordEncoder encoder,
			@Value("${security.admin.login}") String login,
			@Value("${security.admin.password}") String password) {
		this.repository = repository;
		this.encoder = encoder;
		this.login = login;
		this.password = password;
	}

	@Override
	public void run(ApplicationArguments args) {
		if (!StringUtils.hasText(login) || !StringUtils.hasText(password)
				|| repository.findByLogin(login).isPresent()) {
			return;
		}
		repository.save(ApplicationUser.builder()
				.login(login)
				.password(encoder.encode(password))
				.admin(true)
				.build());
	}
}
