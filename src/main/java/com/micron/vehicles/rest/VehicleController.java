package com.micron.vehicles.rest;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.micron.vehicles.domain.Vehicle;
import com.micron.vehicles.domain.dto.PlateDTO;
import com.micron.vehicles.domain.dto.VehicleDTO;
import com.micron.vehicles.repositorys.service.VehicleRepositoryService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/vehicles")
public class VehicleController {

	
	@Autowired
	private VehicleRepositoryService service;
	
	@GetMapping("/all")
	public ResponseEntity<List<VehicleDTO>> getAll() {	
		return ResponseEntity.ok().body(service.findAll().stream().map( vehicle -> new VehicleDTO(vehicle) ).collect(Collectors.toList())  );	
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<VehicleDTO> getById(@PathVariable Long id) {	
		return ResponseEntity.ok().body(new VehicleDTO(service.findById(id)));	
	}
	
	@GetMapping("/{plateValue}/{renavam}")
	public ResponseEntity<VehicleDTO> getByPlateValueAndRenavam(@PathVariable("plateValue") String plateValue, @PathVariable("renavam") String renavam ) {
		return ResponseEntity.ok().body(new VehicleDTO(service.findByPlateAndRenavam(plateValue, renavam)));
	}
	
	@GetMapping("/owner/{cpf}")
	public ResponseEntity<List<VehicleDTO>> getAllByOwnerCpf(@PathVariable String cpf){
		return ResponseEntity.ok().body(service.findAllByOwnerCpf(cpf).stream().map( vehicle -> new VehicleDTO(vehicle) ).collect(Collectors.toList()) );
	}
	
	@PostMapping
	public ResponseEntity<Vehicle> save(@RequestBody @Valid VehicleDTO vehicle) {
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(service.save(vehicle).getId()).toUri();

		return ResponseEntity.created(uri).build();
		
	}


	@PatchMapping
	public ResponseEntity<VehicleDTO> updateVehiclePlate(@RequestBody PlateDTO plate){	
		String plateValue = plate.getPlateValue();
		return ResponseEntity.ok().body(new VehicleDTO(service.updateVehicleToMercosulPlate(plateValue)));
	}	
}
