package com.micron.vehicles.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_MODEL")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Model implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name="Marca")
	private String brand;

	@Column(name="Nome_do_modelo")
	private String modelName;

	@Column (name="Ano_Do_Modelo")
	@DateTimeFormat(pattern = "yyyy")
	@CreatedDate
	private Date fabricationYear;
	
	@Column (name="Ano_De_Fabricacao")
	@DateTimeFormat(pattern = "yyyy")
	private Date modelYear;
	
	@Column(name="Quantidade_De_Passageiros")
	private Integer quantityOfPassengers;
	
	@JsonIgnore
	@OneToMany(mappedBy = "model", fetch = FetchType.LAZY)
	private List<Vehicle> vehicles = new ArrayList<>();

	public Model(String brand, String modelName, Date fabricationDate, Date modelDate,Integer quantityOfPassengers) {
		this.brand = brand;
		this.modelName = modelName;
		this.fabricationYear = fabricationDate;
		this.modelYear = modelDate;
		this.quantityOfPassengers = quantityOfPassengers;
}


}
