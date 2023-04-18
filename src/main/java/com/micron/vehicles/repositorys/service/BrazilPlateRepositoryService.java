package com.micron.vehicles.repositorys.service;

import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.BrazilPlate;
import com.micron.vehicles.domain.Plate;
import com.micron.vehicles.repositorys.BrazilPlateRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrazilPlateRepositoryService {

	protected final BrazilPlateRepository repository;
	
	public Plate save(BrazilPlate plate) {
	
		return repository.save(plate);
	}
	
	public Plate findById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	public void deletePlate(BrazilPlate plate) {
		repository.delete(plate);
	}
	
}
