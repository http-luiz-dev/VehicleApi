package com.micron.vehicles.domain.dto;

import jakarta.validation.constraints.NotEmpty;

import org.hibernate.validator.constraints.br.CPF;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OwnerDTO {

	@NotEmpty(message="name field can't be empty")
	private String name;
	
	@CPF(message="Invalid cpf")
	private String cpf;

}
