package com.micron.vehicles.domain.service;

import java.text.SimpleDateFormat;

public class SimpleDateFormatService {
	public static final SimpleDateFormat VEHCILE_SIMPLE_DATE_FORMAT  = new SimpleDateFormat("dd/MM/yyyy");
	public static final SimpleDateFormat MODEL_SIMPLE_DATE_FORMAT = new SimpleDateFormat("yyyy");
	
	private SimpleDateFormatService() {
		
	}
}
