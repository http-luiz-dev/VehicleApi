package com.micron.vehicles.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micron.vehicles.domain.Plate;


public interface PlateRepository extends JpaRepository<Plate, Long>{

	@Query(value="SELECT * FROM TB_PLATE WHERE PLATE_VALUE = ?", nativeQuery = true)
	Plate findByPlateValue(String plateValue);
	
	@Query(value= "DELETE * FROM TB_PLATE WHERE PLATE_VALUE = ?", nativeQuery = true)
	void deleteByPlateValue(String plateValue);
	
}

	
	
