package com.micron.vehicles.repositorys.service;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.Model;
import com.micron.vehicles.domain.dto.ModelDTO;
import com.micron.vehicles.domain.service.SimpleDateFormatService;
import com.micron.vehicles.exception.IllegalDateFormatException;
import com.micron.vehicles.exception.ObjectNotFoundException;
import com.micron.vehicles.repositorys.ModelRepository;

@Service
public class ModelRepositoryService {
	
	@Autowired
	private ModelRepository repository;

	public List<Model> findAll(){
		return repository.findAll();
	};

	public List<Model> findByName(String modelName) {
		return repository.findByNameLike("%"+modelName+"%");
	}

	public Model save(ModelDTO modelDto) {
		return repository.save(fromModel(modelDto));
	}

	
	private Model fromModel(ModelDTO modelDto) {
		if(Integer.parseInt(modelDto.getModelYear()) < 1960 || Integer.parseInt(modelDto.getFabricationYear()) < 1960) {
			throw new IllegalArgumentException("The minimal fabrication or model year is 1960");		
		}	
		
		String brand = modelDto.getBrand();
		String modelName = modelDto.getModelName();

		Date fabricationDate = new Date();
		Date modelDate = new Date();
		
		try {
			modelDate = (SimpleDateFormatService.MODEL_SIMPLE_DATE_FORMAT.parse(modelDto.getModelYear()));
			fabricationDate = (SimpleDateFormatService.MODEL_SIMPLE_DATE_FORMAT.parse(modelDto.getFabricationYear()));
		} catch (ParseException e) {
			throw new IllegalDateFormatException("Invalid date the format is (yyyy)");
		}
		return new Model(brand, modelName, fabricationDate, modelDate, modelDto.getQuantityOfPassangers());
	}

	public Model findById(Long id) {
		return repository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Model of id " + id + "not found "));
	}
	
	
	public ModelDTO fromDTO(Model model) {
		Calendar fabricationYear = Calendar.getInstance();
		fabricationYear.setTime(model.getFabricationYear());
		
		Calendar modelYear = Calendar.getInstance();
		modelYear.setTime(model.getModelYear());
		
		return new ModelDTO(model.getId(),model.getBrand() ,model.getModelName(), String.valueOf(modelYear.get(Calendar.YEAR)) , String.valueOf(fabricationYear.get(Calendar.YEAR)), model.getQuantityOfPassengers());

	}
	
}
