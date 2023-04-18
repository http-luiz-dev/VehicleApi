package com.micron.vehicles.rest;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.micron.vehicles.domain.dto.ModelDTO;
import com.micron.vehicles.repositorys.service.ModelRepositoryService;

@RestController
@RequestMapping(value="/api/models")
@CrossOrigin("*")
public class ModelController {

	@Autowired
	private ModelRepositoryService service;
	
	@GetMapping(value="/{id}")
	public ResponseEntity<ModelDTO> findById(@PathVariable("id") Long id){ 
		return ResponseEntity.ok().body(service.fromDTO(service.findById(id)));
	}
	
	@GetMapping(value="/find/{name}")
	public ResponseEntity<List<ModelDTO>> findAllByName(@PathVariable("name") String name){
		List<ModelDTO> models = service.findByName(name).stream().map(x -> service.fromDTO(x)).collect(Collectors.toList()); 
		return ResponseEntity.ok().body(models);
	}
	
	@GetMapping
	public ResponseEntity<List<ModelDTO>> findAll(){
		List<ModelDTO> models = service.findAll().stream().map(x -> service.fromDTO(x)).collect(Collectors.toList()); 
		return ResponseEntity.ok().body(models);
	}
	
	@PostMapping
	public ResponseEntity<ModelDTO> saveModel(@RequestBody @Valid ModelDTO model){	
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{name}").buildAndExpand((service.save(model)).getModelName()).toUri();
		return ResponseEntity.created(uri).build();
	}
	
}
