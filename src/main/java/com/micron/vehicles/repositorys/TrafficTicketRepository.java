package com.micron.vehicles.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micron.vehicles.domain.TrafficTicket;

public interface TrafficTicketRepository extends JpaRepository<TrafficTicket, Long>{

}
