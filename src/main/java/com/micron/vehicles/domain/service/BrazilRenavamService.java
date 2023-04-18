package com.micron.vehicles.domain.service;

public class BrazilRenavamService implements RenavamService{

	@Override
	public String generetedRenavam() {
		
		String[] numbers = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };
		String renavam = "";
		// LLL NLNN
			
			while (renavam.length() < 9) {	
					Integer number = (int) Math.floor(Math.random() * (10 - 0) + 0);
					renavam += numbers[number];		
			}		
		
		return renavam;
	}

}
