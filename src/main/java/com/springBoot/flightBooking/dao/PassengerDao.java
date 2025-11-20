package com.springBoot.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.springBoot.flightBooking.entity.Passenger;
import com.springBoot.flightBooking.repository.PassengerRepository;

@Repository
public class PassengerDao {
	@Autowired
	private PassengerRepository passengerRepository;

	public Passenger addPassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}

	public Optional<Passenger> getPassengerById(Integer id) {
		return passengerRepository.findById(id);

	}

	// get all passengers
	public List<Passenger> getAllPassengers() {
		return passengerRepository.findAll();
	}

	// get Passenger By ContactNumber
	public List<Passenger> getPassengerByContactNumber(long contactNo) {
		return passengerRepository.getPassengerByContactNo(contactNo);

	}

	// get passenger by pagination and sorting
	public Page<Passenger> getPassengerBypageAndSort(Integer pageNumber, Integer pageSize, String field) {
		return passengerRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field)));

	}

}
