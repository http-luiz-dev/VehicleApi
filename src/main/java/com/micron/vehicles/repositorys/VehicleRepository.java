package com.micron.vehicles.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micron.vehicles.domain.Plate;
import com.micron.vehicles.domain.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long>{

	@Query
	Vehicle findByPlateAndRenavam(Plate plateValue, String renavam);

	@Query
	Vehicle findByPlate(Plate plate);
	
	
	@Query
	Vehicle findByRenavam(String renavam);
}
