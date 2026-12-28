package com.micron.vehicles.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.micron.vehicles.domain.dto.TrafficTicketDTO;
import com.micron.vehicles.domain.service.RenavamService;
import com.micron.vehicles.domain.service.SimpleDateFormatService;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Table(name="vehicle")
@NoArgsConstructor

@EqualsAndHashCode
@AllArgsConstructor
public class Vehicle implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Getter
	@Setter
	@Column(name="id")
	private Long id;
	
	@Column(name = "purchase_date")
	@Getter
	@Setter
	@Temporal(TemporalType.DATE)
	private Date purchaseDate;
	
	@Getter
	@Setter
	@Column(name = "color")
	private String color;
	
	@Getter
	@Setter
	@Column(name = "renavam")
	private String renavam;
	
	@Getter
	@Setter
	@ManyToOne
	@JoinColumn(name = "model_id")
	private Model model;
	
	@Getter
	@Setter
	@ManyToOne(cascade=CascadeType.PERSIST)
	@JoinColumn(name = "owrner_id")
	private Owner owner;
	
	@Getter
	@Setter
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "plate_id")
	private Plate plate;
	
	@JsonIgnore
	@OneToMany(mappedBy = "vehicle", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	private List<TrafficTicket> tickets = new ArrayList<>();
	
	
	public Vehicle(RenavamService renavam) {	
		this.renavam = renavam.generetedRenavam();
	}
	
	
	public void addTicket(TrafficTicket ticket) {
		this.tickets.add(ticket);
	}
	
	public List<TrafficTicketDTO> getDTOTickets(){
		return this.tickets.stream().map( ticket -> new TrafficTicketDTO(SimpleDateFormatService.VEHCILE_SIMPLE_DATE_FORMAT.format(ticket.getPostingDate()), ticket.getDescription(), ticket.getType(), ticket.getStatus())).collect(Collectors.toList());
	}
}
