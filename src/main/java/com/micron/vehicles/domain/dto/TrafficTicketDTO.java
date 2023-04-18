package com.micron.vehicles.domain.dto;

import java.io.Serializable;

import com.micron.vehicles.domain.enums.PaymentStatus;
import com.micron.vehicles.domain.enums.TicketType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrafficTicketDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String postingDate;

	private String description;

	private TicketType type;

	private PaymentStatus status;

}
