package com.micron.vehicles.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_OWNER")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Owner implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column
	private String name;

	@Column
	private String cpf;
	
	@JsonIgnore
	@OneToMany(mappedBy = "owner", fetch = FetchType.LAZY)
	private List<Vehicle> vehicles = new ArrayList<>();

	public Owner(String name, String cpf) {
		this.name = name;
		this.cpf = cpf;
	}
	
	public void addVehicle(Vehicle vehicle) {
		vehicles.add(vehicle);
	}
}
	

	
	