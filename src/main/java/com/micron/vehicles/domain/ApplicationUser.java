package com.micron.vehicles.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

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
