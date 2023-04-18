package com.micron.vehicles.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.micron.vehicles.domain.service.RenavamService;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name="vehicle")
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Vehicle implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="id")
	private Long id;
	
	@Column(name = "purchase_date")
	@Temporal(TemporalType.DATE)
	private Date purchaseDate;
	
	@Column(name = "color")
	private String color;
	
	@Column(name = "renavam")
	private String renavam;
	
	
	@ManyToOne
	@JoinColumn(name = "model_id")
	private Model model;
	
	@ManyToOne(cascade=CascadeType.PERSIST)
	@JoinColumn(name = "owrner_id")
	private Owner owner;
	
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "plate_id")
	private Plate plate;
	
	@JsonIgnore
	@OneToMany(mappedBy = "vehicle", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	private List<TrafficTicket> tickets = new ArrayList<>();
	
	
	public Vehicle(RenavamService renavam) {	
		this.renavam = renavam.generetedRenavam();
	}
	
}
