package com.micron.vehicles.repositorys;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micron.vehicles.domain.Model;


public interface ModelRepository extends JpaRepository<Model, Long>{

	@Query(value = " select * from tb_model where UPPER(nome_do_modelo) like Upper(?)", nativeQuery = true)
	List<Model> findByNameLike(String  name); 
}
