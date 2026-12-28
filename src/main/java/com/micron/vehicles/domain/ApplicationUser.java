package com.micron.vehicles.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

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
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Long id;
	
	@Column(name = "LOGIN")
	@NotEmpty(message = "login field is required")
	private String login;
	
	@Column(name = "PASSWORD")
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@NotEmpty(message = "password field is required")
	private String password;
	
	@Column(name = "ADMIN")
	@NotNull(message = "admin field is required")
	private boolean admin;
}
