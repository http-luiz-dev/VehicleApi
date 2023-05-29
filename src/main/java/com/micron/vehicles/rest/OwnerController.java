package com.micron.vehicles.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micron.vehicles.domain.dto.OwnerDTO;
import com.micron.vehicles.repositorys.service.OwnerRepositoryService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/api/owners")
@RequiredArgsConstructor
public class OwnerController {	
	
	
	private final OwnerRepositoryService ownerService;
	
	@GetMapping("/{id}")
	public ResponseEntity<OwnerDTO> getById(@PathVariable("id") Long id) {
		return ResponseEntity.ok().body(ownerService.fromOwnerDTO(ownerService.findById(id)));
	}
	
}
