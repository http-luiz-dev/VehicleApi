package com.micron.vehicles.domain.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@Data
public class ModelDTO {	

	private Long id;
	
	@NotEmpty(message= "brand field cant't be empty")
	private String brand;
	
	@NotEmpty(message= "Name field cant't be empty")
	private String modelName;
	
	@Pattern(regexp = "\\d{4}" ,message = "The date pattern is yyyy")
	private String fabricationYear;
	
	@Pattern(regexp = "\\d{4}", message = "The date pattern is yyyy")
	private String modelYear;
		
	@NotNull(message= "Quantity of passangers field cant't be null")
	private Integer quantityOfPassangers;

	public ModelDTO(Long id,  
			 String brand,
			 String modelName,
			 String fabricationYear,
			 String modelYear,
			 Integer quantityOfPassangers) {
	
		this.id = id;
		this.brand = brand;
		this.modelName = modelName;
		this.fabricationYear = fabricationYear;
		this.modelYear = modelYear;
		this.quantityOfPassangers = quantityOfPassangers;
	}	
}