package com.micron.vehicles.config;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
public class InitConfig {

	@Autowired
	private VehicleRepository repository;
	
	@Autowired
	private ModelRepository modelRepository;
	@Bean
	public void inicializarVeiculos() throws ParseException {
		
		
		Plate p1 = new BrazilPlate("Belem-PA");
		Plate p2 = new MercosulPlate("Belem-PA");

		
		Owner o1 = new Owner("REMOVIDO", "REMOVIDO");
	
	
		
		Date year = new Date();
		
		Model m1 = new Model("Chevrolet","Onix", year ,year, 5);
		Model m2 = new Model("Chevrolet","Prisma", year ,year, 5);
		Model m3 = new Model("Chevrolet","Tracker", year ,year, 5);
		Model m4 = new Model("Chevrolet","S10", year ,year, 5);
		Model m5 = new Model("Chevrolet","Revenge", year ,year, 5);
		modelRepository.saveAll(Arrays.asList(m1, m2,m3,m4,m5));
		
		//Model m2 = new Model(null, "CHEVROLET", "Onix",new Date() ,new Date(),VehicleType.CAR);
		//modelRepository.save(m2);
		List<TrafficTicket> list = new ArrayList<>();
		 
	
		
		Vehicle v1 = new Vehicle(null, new Date(), "Azul", "11111111111", m1, o1, p1, list );
		
		Vehicle v2 = new Vehicle(null, new Date(), "Azul", "21111111111", m2, o1, p2, list );

		p1.setVehicleId(v1);	
		v1.getTickets().add(new TrafficTicket(null, new Date(),"Multa de velocidade alta", TicketType.SERIUS, PaymentStatus.PENDANT,v1));
		//o1.addVehicle(v1);
		
		
		repository.saveAll(Arrays.asList(v1, v2));
		
		
		
		
		
	}
}