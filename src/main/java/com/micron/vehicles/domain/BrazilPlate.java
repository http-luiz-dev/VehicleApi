package com.micron.vehicles.domain;

import javax.persistence.Entity;

import com.micron.vehicles.domain.service.BrazilPlateService;

import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class BrazilPlate extends Plate {

	private static final long serialVersionUID = 1L;


	
	public BrazilPlate(String location) {
 
		super(location, new BrazilPlateService());

	}

}
