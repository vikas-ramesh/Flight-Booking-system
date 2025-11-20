package com.springBoot.flightBooking.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.springBoot.flightBooking.dto.BookingStatus;
import com.springBoot.flightBooking.dto.PaymentMode;
import com.springBoot.flightBooking.dto.PaymentStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(exclude = "booking")  // exclude back reference
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private LocalDate paymentDate;
	private double amount;
	@Enumerated(EnumType.STRING)
	private PaymentMode mode;
	@Enumerated(EnumType.STRING)
	private PaymentStatus status;
	
	@JsonIgnore
	@OneToOne(mappedBy = "payment" )
	private Booking booking;
}
