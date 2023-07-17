package com.micron.vehicles.rest;

import java.net.URI;
import java.text.ParseException;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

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
		return ResponseEntity.ok().body(service.findAll().stream().map( vehicle -> service.fromDTO(vehicle) ).collect(Collectors.toList())  );	
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<VehicleDTO> getById(@PathVariable Long id) {	
		return ResponseEntity.ok().body(service.fromDTO(service.findById(id)));	
	}
	
	@GetMapping("/{plateValue}/{renavam}")
	public ResponseEntity<VehicleDTO> getByPlateValueAndRenavam(@PathVariable("plateValue") String plateValue, @PathVariable("renavam") String renavam ) {
		return ResponseEntity.ok().body(service.fromDTO(service.findByPlateAndRenavam(plateValue, renavam)));
	}
	
	@PostMapping
	public ResponseEntity<VehicleDTO> postVehicle(@RequestBody @Valid VehicleDTO vehicle) throws ParseException {
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(service.fromDTO(service.save(vehicle)).getId()).toUri();

		return ResponseEntity.created(uri).build();
		
	}
	
	@PatchMapping("/{plateValue}")
	public ResponseEntity<VehicleDTO> updateVehiclePlate(@PathVariable String plateValue){	
		return ResponseEntity.ok().body(service.fromDTO(service.updateVehicleToMercosulPlate(plateValue)));
	}	
}
