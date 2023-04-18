package com.micron.vehicles.domain.dto;

import javax.validation.constraints.NotEmpty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlateDTO {

	@NotEmpty(message = "location field can't be empty")
	private String location;

	private String plateValue;
	
	
	
	
	@NotEmpty(message = "service field can't be empty")
	private String service;

	public PlateDTO(@NotEmpty(message = "location field can't be empty") String location,
			@NotEmpty(message = "service field can't be empty") String service) {
		super();
		this.location = location;
		this.service = service;
	}

	
	
	
	
}
