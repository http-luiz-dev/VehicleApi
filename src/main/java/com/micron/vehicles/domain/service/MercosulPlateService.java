package com.micron.vehicles.domain.service;

public class MercosulPlateService implements PlateService{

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
				if(plate.length() != 4) {
					Integer number = (int) Math.floor(Math.random() * (9 - 0) + 0);
					plate += numbers.charAt(number);
				}else {
					Integer letter = (int) Math.floor(Math.random() * (25 - 0) + 0);
					plate += leters.charAt(letter);
				}
				
				
			}		
		
		return plate;
	}
}
