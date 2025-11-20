package com.springBoot.flightBooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springBoot.flightBooking.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Integer> {
	//get passenger by contact number
		public List<Passenger> getPassengerByContactNo(long contactNo);
}
