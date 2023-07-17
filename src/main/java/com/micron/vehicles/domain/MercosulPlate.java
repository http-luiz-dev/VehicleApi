package com.micron.vehicles.domain;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import com.micron.vehicles.domain.service.MercosulPlateService;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Setter
@Getter
public class MercosulPlate extends Plate {

	private static final long serialVersionUID = 1L;
	

	
	@JoinColumn
	@OneToOne
	private BrazilPlate previousPlate;
	
	public MercosulPlate(String location) {
 
		super(location, new MercosulPlateService());
		
		

	}
	
	public BrazilPlate getPreviousPlate() {
		if(previousPlate == null) {
			BrazilPlate plate = new BrazilPlate();
			plate.setPlateValue("");
			return plate;
		} 
		return this.previousPlate;
	}
	
	
	
}
