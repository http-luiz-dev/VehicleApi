package com.micron.vehicles.domain;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.micron.vehicles.domain.service.BrazilPlateService;
import com.micron.vehicles.domain.service.PlateService;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="TB_PLATE")
public abstract class Plate implements Serializable{

	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private  Long id;
	
	@Column(name="plate_value")
	private String plateValue;
	
	
	@OneToOne(mappedBy = "plate", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	@JsonIgnore
	private Vehicle vehicleId;
	
	
	@Column
	private String location;
	
	public Plate(String location, PlateService service) {
		
		this.location = location;
		
		plateValue = service.generatedPlate();
		if(service instanceof BrazilPlateService) {
			
			this.location = location;
		}else {
			
			this.location = "BR-"+location;
		}
		
	}
	


	
}
