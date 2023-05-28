package com.micron.vehicles.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micron.vehicles.domain.Owner;



public interface OwnerRepository extends JpaRepository<Owner,Long> {
	
	@Query(value = " SELECT * FROM TB_OWNER WHERE CPF = ? ", nativeQuery = true)
	Owner findByCpf(String cpf);

}
