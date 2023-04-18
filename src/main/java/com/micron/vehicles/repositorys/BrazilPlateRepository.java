package com.micron.vehicles.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micron.vehicles.domain.BrazilPlate;


public interface BrazilPlateRepository extends JpaRepository<BrazilPlate, Long>  {

	
}
