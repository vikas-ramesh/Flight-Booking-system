package com.springBoot.flightBooking.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.springBoot.flightBooking.dto.PassengerGender;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Passenger {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private int age;
	
	@Enumerated(EnumType.STRING)
	private PassengerGender gender;
	
	private int seatNumber;
	private Long contactNo;
	
	@ManyToOne
	@JoinColumn
	@JsonIgnore
	private Booking booking;
}
