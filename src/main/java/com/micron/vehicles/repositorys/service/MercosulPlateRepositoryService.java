package com.micron.vehicles.repositorys.service;

import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.MercosulPlate;
import com.micron.vehicles.domain.Plate;
import com.micron.vehicles.repositorys.MercosulPlateRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MercosulPlateRepositoryService {

	protected final MercosulPlateRepository repository;
	
	public Plate save(MercosulPlate plate) {
	
		return repository.save(plate);
	}
	
	public Plate findById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public void delete(MercosulPlate plate) {
		repository.delete(plate);
		
	}
	
}
