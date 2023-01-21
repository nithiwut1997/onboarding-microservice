package com.ttb.onboardingmicroservice.models.exceptions;

public class CustomerNotFoundException extends RuntimeException {
	public CustomerNotFoundException() {
		super("Customer not found");
	}	 
}
