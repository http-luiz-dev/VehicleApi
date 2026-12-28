package com.micron.vehicles.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicationUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;
	
	@Column(name = "LOGIN")
	@NotEmpty(message = "login field is required")
	private String login;
	
	@Column(name = "PASSWORD")
	@NotEmpty(message = "password field is required")
	private String password;
	
	@Column(name = "ADMIN")
	@NotNull(message = "admin field is required")
	private boolean admin;
}
