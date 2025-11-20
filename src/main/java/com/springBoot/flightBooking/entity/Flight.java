package com.springBoot.flightBooking.entity;

import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Flight {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String airline;
	private String source;
	private String destination;
	private LocalTime departureTime;
	private LocalTime arrivalTime;
	private int totalSeats;
	private double price;
	
	@JsonIgnore
	@OneToMany(mappedBy = "flight")
	private List<Booking> bookings;
}
