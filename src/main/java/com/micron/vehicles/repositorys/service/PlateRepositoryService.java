package com.micron.vehicles.repositorys.service;

import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.BrazilPlate;
import com.micron.vehicles.domain.MercosulPlate;
import com.micron.vehicles.domain.Plate;
import com.micron.vehicles.domain.dto.PlateDTO;
import com.micron.vehicles.domain.service.BrazilPlateService;
import com.micron.vehicles.domain.service.MercosulPlateService;
import com.micron.vehicles.exception.InvalidPlateServiceException;
import com.micron.vehicles.exception.ObjectNotFoundException;
import com.micron.vehicles.exception.PlateBaseFullException;
import com.micron.vehicles.repositorys.PlateRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlateRepositoryService {

	protected final PlateRepository plateRepository;
	protected final BrazilPlateRepositoryService brazilPlateService;
	protected final MercosulPlateRepositoryService mercosulPlateService;
	
	
	public Plate findById(Long id) {

		return plateRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Plate Not Found"));
	}

	public Plate findByPlateValue(String plateValue) {
		Plate foundPlate = plateRepository.findByPlateValue(plateValue);
		
		if(foundPlate == null) {
			throw new ObjectNotFoundException("Plate not found");
		}
		
		return foundPlate;
		
	}
	
	public void delete(Plate plate) {
		if(plate instanceof BrazilPlate ) {
			brazilPlateService.deletePlate((BrazilPlate)plate);
		}else {
			mercosulPlateService.delete((MercosulPlate) plate);
		}
		
		plateRepository.delete(plate);
		
	}
		
	public Plate fromPlate(PlateDTO plateDTO) {
		if (plateDTO.getService().toUpperCase().equals("BRAZILPLATESERVICE")) {
			if (brazilPlateService.findById(175760000l) != null) {
				throw new PlateBaseFullException("Brazil plate is full");
			}

			String plateValue = new BrazilPlateService().generatedPlate();

			while (plateRepository.findByPlateValue(plateValue) != null) {
				plateValue = new BrazilPlateService().generatedPlate();
			}

			Plate plate = new BrazilPlate(plateDTO.getLocation());

			return plate;

		} else if (plateDTO.getService().toUpperCase().equals("MERCOSULPLATESERVICE")) {
			if (mercosulPlateService.findById(456976000l) != null) {
				throw new PlateBaseFullException("Mercosul plate is full");
			}

			String plateValue = new MercosulPlateService().generatedPlate();

			while (plateRepository.findByPlateValue(plateValue) != null) {
				plateValue = new MercosulPlateService().generatedPlate();
			}

			Plate plate = new MercosulPlate(plateDTO.getLocation());

			return plate;

		} else {
			throw new InvalidPlateServiceException("Select service (MERCOSULPLATESERVICE OR BRAZILPLATESERVICE)");
	}

}

	public PlateDTO fromDTO(Plate plate) {
		String service = "";
		
		if(plate instanceof BrazilPlate) {
			service = "BrazilPlateService";
		}else {
			service = "MercosulPlateService";
		}
		
		return new PlateDTO(plate.getLocation(), plate.getPlateValue(), service);
	}


}
