package com.micron.vehicles.rest.errors;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ValidationError extends StandardError{
	
	private static final long serialVersionUID = 1L;
	private List<FieldError> errors;
}
