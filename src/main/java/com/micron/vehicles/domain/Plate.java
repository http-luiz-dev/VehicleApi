package com.micron.vehicles.domain;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.micron.vehicles.domain.service.MercosulPlateService;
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
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
		this.plateValue = service.generatedPlate();
		
		if(service instanceof MercosulPlateService) {
			this.location = "BR-"+location;
		}
		
	}
	


	
}
