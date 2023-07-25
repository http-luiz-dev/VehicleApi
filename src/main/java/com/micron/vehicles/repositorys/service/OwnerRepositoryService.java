package com.micron.vehicles.repositorys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micron.vehicles.domain.Owner;
import com.micron.vehicles.domain.dto.OwnerDTO;
import com.micron.vehicles.exception.DivergentInformationException;
import com.micron.vehicles.exception.ObjectNotFoundException;
import com.micron.vehicles.repositorys.OwnerRepository;

@Service
public class OwnerRepositoryService {

	@Autowired
	private OwnerRepository ownerRespository;

	public Owner findById(Long id) {
		return ownerRespository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Owner of id " + id + " not found"));
	}
	
	public Owner findByCpf(String cpf) {
		
		if(ownerRespository.findByCpf(cpf) == null) {
			throw new ObjectNotFoundException("Owner not found");
		}
		
		return ownerRespository.findByCpf(cpf);
	}
	
	public Owner loadOrCreateOwner(OwnerDTO ownerDTO) {
		Owner owner = new Owner();

		if (ownerRespository.findByCpf(ownerDTO.getCpf()) == null) {
			owner.setCpf(ownerDTO.getCpf());
			owner.setName(ownerDTO.getName());

			return  owner;

		} else {
			owner = findByCpf(ownerDTO.getCpf());
			return owner;
		}
	}
	
	
	
	public void verifyDivergentInformationExceptionFromOwner(OwnerDTO ownerDTO) {
			
		boolean cpfIsNotEquals = false;
		
		if(ownerRespository.findByCpf(ownerDTO.getCpf()) != null) {
			cpfIsNotEquals = !(findByCpf(ownerDTO.getCpf()).getName()
					.equals(ownerDTO.getName()));
		}
		
		if (cpfIsNotEquals) {
			throw new DivergentInformationException("This cpf already registered in our data base with other name");
		}
	}
	
	public OwnerDTO fromOwnerDTO(Owner owner){
	
	return new OwnerDTO(owner.getName(), owner.getCpf());
	

}	

	
}