package com.micron.vehicles.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micron.vehicles.domain.dto.PlateDTO;
import com.micron.vehicles.repositorys.service.PlateRepositoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/plates")
@RequiredArgsConstructor
@CrossOrigin("*")
public class PlateController {

	private PlateRepositoryService service;
	
	@GetMapping("/{id}")
	public  ResponseEntity<PlateDTO> findById(@PathVariable Long id) {
	return ResponseEntity.ok().body(service.fromDTO(service.findById(id)));
	}
	
		
	
	
}
