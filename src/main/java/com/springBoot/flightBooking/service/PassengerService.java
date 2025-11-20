package com.springBoot.flightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.springBoot.flightBooking.dao.PassengerDao;
import com.springBoot.flightBooking.dto.ResponseStructure;
import com.springBoot.flightBooking.entity.Passenger;
import com.springBoot.flightBooking.exception.IdNotFoundException;
import com.springBoot.flightBooking.exception.NoRecordAvailableException;

@Service
public class PassengerService {

	@Autowired
	private PassengerDao passengerDao;

	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger) {
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();

		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight record was saved...✅");
		response.setData(passengerDao.addPassenger(passenger));
		return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id) {

		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		Optional<Passenger> opt = passengerDao.getPassengerById(id);

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight Record with id '" + id + "' was retrieved...✅");
			response.setData(opt.get());

			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.OK);

		} else {

			throw new IdNotFoundException("Flight Record with id '" + id + "' was not exist in Database");
		}

	}

	// get all passengers
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengers() {
		List<Passenger> passengers = passengerDao.getAllPassengers();
		if (!passengers.isEmpty()) {

			ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Passengers records found");
			response.setData(passengers);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.FOUND);
		} else
			throw new NoRecordAvailableException("No passenger record found");
	}

	// updata passenger
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger) {
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();

		if (passenger.getId() == null)
			throw new IdNotFoundException("You should provide id");

		Optional<Passenger> optional = passengerDao.getPassengerById(passenger.getId());
		if (optional.isPresent()) {

			Passenger existingPassenger = optional.get();

			// 🔹 Merge new data while preserving booking
			existingPassenger.setName(passenger.getName());
			existingPassenger.setAge(passenger.getAge());
			existingPassenger.setGender(passenger.getGender());
			existingPassenger.setSeatNumber(passenger.getSeatNumber());
			existingPassenger.setContactNo(passenger.getContactNo());
			Passenger savedPassenger = passengerDao.addPassenger(existingPassenger);

			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("your data has been updated");
			response.setData(savedPassenger);
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.OK);

		} else
			throw new NoRecordAvailableException("No record found with you provided object id");

	}

	// get passenger by contact number
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(long contactNo) {
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		List<Passenger> passengers = passengerDao.getPassengerByContactNumber(contactNo);

		if (!passengers.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("data found on :" + contactNo);
			response.setData(passengers);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);

		} else
			throw new NoRecordAvailableException("No record found with you provided contactnumber");

	}

	// getPassengerBypageAndSort
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerBypageAndSort(Integer pageNumber,
			Integer pageSize, String field) {
		ResponseStructure<Page<Passenger>> response = new ResponseStructure<Page<Passenger>>();
		Page<Passenger> passengers = passengerDao.getPassengerBypageAndSort(pageNumber, pageSize, field);
		if (passengers.isEmpty())
			throw new NoRecordAvailableException("Recoreds not available ");

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("here is your records ");
		response.setData(passengers);
		return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response, HttpStatus.OK);

	}

}
