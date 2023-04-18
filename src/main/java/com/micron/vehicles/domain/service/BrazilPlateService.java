package com.micron.vehicles.domain.service;

public class BrazilPlateService implements PlateService{

	@Override
	public String generatedPlate() {
		String leters =  "ABCDEFGHIJKLMNOPQRSTUVXWYZ";
		String numbers = "0123456789";
		String plate = "";
		// LLL NLNN
		
			while (plate.length() < 7) {

				while (plate.length() < 3) {
					Integer letter = (int) Math.floor(Math.random() * (25 - 0) + 0);
					plate += leters.charAt(letter);
				}
				Integer number = (int) Math.floor(Math.random() * (10 - 0) + 0);
				plate += numbers.charAt(number);

			}		
		
		return plate;
	}


	
}
