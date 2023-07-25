package com.micron.vehicles.repositorys.service;

import java.text.SimpleDateFormat;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.BrazilPlate;
import com.micron.vehicles.domain.MercosulPlate;
import com.micron.vehicles.domain.Model;
import com.micron.vehicles.domain.Owner;
import com.micron.vehicles.domain.Plate;
import com.micron.vehicles.domain.Vehicle;
import com.micron.vehicles.domain.dto.OwnerDTO;
import com.micron.vehicles.domain.dto.PlateDTO;
import com.micron.vehicles.domain.dto.VehicleDTO;
import com.micron.vehicles.domain.service.BrazilRenavamService;
import com.micron.vehicles.exception.ObjectNotFoundException;
import com.micron.vehicles.repositorys.VehicleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class VehicleRepositoryService {
	public static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	private final VehicleRepository repository;

	private final PlateRepositoryService plateService;

	private final OwnerRepositoryService ownerService;

	private final ModelRepositoryService modelService;



	@Transactional
	public Vehicle save(VehicleDTO vehicle) {

		Vehicle savedVehicle = new Vehicle(new BrazilRenavamService());
		
		OwnerDTO ownerData = new OwnerDTO(vehicle.getOwnerName(), vehicle.getOwnerCpf());
		
		ownerService.verifyDivergentInformationExceptionFromOwner(ownerData);
		Owner owner = ownerService.loadOrCreateOwner(ownerData);
		Model model = modelService.findById(vehicle.getModelId());
		
		savedVehicle.setPurchaseDate(vehicle.getPurchaseDate());
		savedVehicle.setColor(vehicle.getColor());
		savedVehicle.setPlate(plateService.fromPlate(new PlateDTO(vehicle.getPlateLocation(), vehicle.getService())));
		savedVehicle.setModel(model);
		
		owner.addVehicle(savedVehicle);
		savedVehicle.setOwner(owner);
		
		repository.save(savedVehicle);
		return savedVehicle;

	}

	public Vehicle findById(Long id) {
		return repository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Vehicle of id " + id + "Not found"));
	}
	
	public List<Vehicle> findAll() {
		return repository.findAll();
	}

	public Vehicle findByPlateAndRenavam(String plateValue, String renavam) {
		
		if(repository.findByRenavam(renavam)== null){
			throw new ObjectNotFoundException("Vehicle with renavam code " + renavam + " not found");
		}
		
		Plate plate = plateService.findByPlateValue(plateValue);
		Vehicle vehicle = repository.findByPlateAndRenavam(plate, renavam);

		fromDTO(vehicle);

		return vehicle;

	}

	
	@Transactional
	public Vehicle updateVehicleToMercosulPlate(String plateValue) {

		Plate plate = plateService.findByPlateValue(plateValue);
		
		if (plate instanceof MercosulPlate) {
			throw new IllegalArgumentException("It is not possible to change a mercosul plate");
		}

		
		PlateDTO plateDto = new PlateDTO();
		plateDto.setLocation(plate.getLocation());
		plateDto.setService("mercosulplateservice");
		Vehicle vehicle = repository.findByPlate(plate);
	
		MercosulPlate newPlate = (MercosulPlate)plateService.fromPlate(plateDto);
		newPlate.setPreviousPlate((BrazilPlate)plate);
		
		vehicle.setPlate(newPlate);


		return repository.save(vehicle);

	}

	public VehicleDTO fromDTO(Vehicle vehicle) {
		return new VehicleDTO(vehicle);

	}

	

}
