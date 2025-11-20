package com.springBoot.flightBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springBoot.flightBooking.dto.ResponseStructure;
import com.springBoot.flightBooking.entity.Passenger;
import com.springBoot.flightBooking.service.PassengerService;

@RestController
@RequestMapping("/passenger")
public class PassengerController {

	@Autowired
	private PassengerService passengerService;

	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger) {
		return passengerService.addPassenger(passenger);
	}

	// Get all Passengers
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengers() {
		return passengerService.getAllPassengers();
	}

	// get passenger by id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(@PathVariable Integer id) {
		return passengerService.getPassengerById(id);

	}

	// update passenger
	@PutMapping
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(@RequestBody Passenger passenger) {
		return passengerService.updatePassenger(passenger);
	}

	// get passenger by contact number
	@GetMapping("/getByContactNo/{contactNo}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(
			@PathVariable long contactNo) {
		return passengerService.getPassengerByContactNumber(contactNo);
	}

	// get passenger by pagination and sorting
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerBypageAndSort(
			@PathVariable Integer pageNumber, @PathVariable Integer pageSize, @PathVariable String field) {
		return passengerService.getPassengerBypageAndSort(pageNumber, pageSize, field);
	}
}
