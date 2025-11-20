package com.springBoot.flightBooking.exception;

public class NoDataSentException extends RuntimeException{
	public NoDataSentException(String message) {
		super(message);
	}
}
