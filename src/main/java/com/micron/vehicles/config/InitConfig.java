package com.micron.vehicles.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.micron.vehicles.domain.BrazilPlate;
import com.micron.vehicles.domain.MercosulPlate;
import com.micron.vehicles.domain.Model;
import com.micron.vehicles.domain.Owner;
import com.micron.vehicles.domain.Plate;
import com.micron.vehicles.domain.TrafficTicket;
import com.micron.vehicles.domain.Vehicle;
import com.micron.vehicles.domain.enums.PaymentStatus;
import com.micron.vehicles.domain.enums.TicketType;
import com.micron.vehicles.repositorys.ModelRepository;
import com.micron.vehicles.repositorys.VehicleRepository;

@Configuration
@Profile("dev")
public class InitConfig {

	@Autowired
	private VehicleRepository repository;
	@Autowired
	private ModelRepository modelRepository;
	@Bean
	public ApplicationRunner mockDataBaseInitializer() {
		return args -> insertMockData();
	}

	private void insertMockData() {
		
		
		Plate mockBrazilPlate = new BrazilPlate("Belem-PA");
		Plate mockMercosulPlate = new MercosulPlate("Belem-PA");

		
		Owner mockOwner = new Owner("Maria Exemplo", "52998224725");
		
		Date yearFromMockModels = new Date();
		
		Model mockModels[] = {
					new Model("Chevrolet","Onix", yearFromMockModels , yearFromMockModels, 5),
					new Model("Chevrolet","Prisma", yearFromMockModels ,yearFromMockModels, 5),
					new Model("Chevrolet","Tracker", yearFromMockModels ,yearFromMockModels, 5),
					new Model("Chevrolet","S10", yearFromMockModels ,yearFromMockModels, 5),
					new Model("Chevrolet","Revenge", yearFromMockModels ,yearFromMockModels, 5)
				};
		
		modelRepository.saveAll(Arrays.asList(mockModels));
		
	
		List<TrafficTicket> mockTickets = new ArrayList<>();
		
		Vehicle mockVehicles[] = {
				new Vehicle(null, new Date(), "Azul", "11111111111", mockModels[0], mockOwner, mockBrazilPlate, mockTickets ), 
				new Vehicle(null, new Date(), "Azul", "21111111111",  mockModels[1], mockOwner, mockMercosulPlate, mockTickets )
		};
		

		

		mockBrazilPlate.setVehicleId(mockVehicles[0]);	
		mockVehicles[0].addTicket(new TrafficTicket(null, new Date(),"Multa de velocidade alta", TicketType.SERIUS, PaymentStatus.PENDANT, mockVehicles[0]));	
		
		repository.saveAll(Arrays.asList(mockVehicles));
		
		
		
		
		
	}
}