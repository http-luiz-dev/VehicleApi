package com.micron.vehicles.repositorys;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micron.vehicles.domain.ApplicationUser;

public interface UserRepository extends JpaRepository<ApplicationUser, Long>{

	@Query
	Optional<ApplicationUser> findByLogin(String login);
	
}
