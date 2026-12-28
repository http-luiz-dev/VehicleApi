package com.micron.vehicles.domain.dto;

import java.util.Date;
import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import org.hibernate.validator.constraints.br.CPF;

import com.micron.vehicles.domain.BrazilPlate;
import com.micron.vehicles.domain.MercosulPlate;
import com.micron.vehicles.domain.Vehicle;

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

	public VehicleDTO(Vehicle vehicle){

		String plateService = (vehicle.getPlate() instanceof BrazilPlate) ? "BrazilPlateService": "MercosulPlateService";
		PlateDTO plate = new PlateDTO(vehicle.getPlate().getLocation(), vehicle.getPlate().getPlateValue(), plateService);
		this.id = vehicle.getId();
		this.purchaseDate = vehicle.getPurchaseDate();
		this.renavam = vehicle.getRenavam();
		this.color = vehicle.getColor();
		this.modelId = vehicle.getModel().getId();
		this.plateLocation = plate.getLocation();
		this.service = plate.getService();
		this.previousPlateValue =  (vehicle.getPlate() instanceof MercosulPlate)? ((MercosulPlate)vehicle.getPlate()).getPreviousPlate().getPlateValue(): "";
		this.plateValue = plate.getPlateValue();
		this.ownerName = vehicle.getOwner().getName();
		this.ownerCpf = vehicle.getOwner().getCpf();
		this.tickets = vehicle.getDTOTickets();
	}


}
