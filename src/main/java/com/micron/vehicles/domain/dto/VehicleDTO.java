package com.micron.vehicles.domain.dto;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.hibernate.validator.constraints.br.CPF;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleDTO {

	private Long id;
	
	@NotNull(message="purchaseDate field can't be empty")
	private Date purchaseDate;
	
	private String renavam;
	
	@NotEmpty(message="color field can't be empty")
	private String color;
	
	@NotNull(message="modelId field can't be null")
	private Long modelId;
	
	@NotEmpty(message="plate location field can't be empty")
	private String plateLocation;
	
	@NotEmpty(message="service field can't be empty")
	private String service;
	
	private String previousPlateValue = "No previous plate value";
	
	private String plateValue;
	
	@NotEmpty(message="owner field can't be null")

	private String ownerName;

	@CPF(message = "Cpf invalid")
	private String ownerCpf;
	
	
	private List<TrafficTicketDTO> tickets;



	
 

	
	
	
}
