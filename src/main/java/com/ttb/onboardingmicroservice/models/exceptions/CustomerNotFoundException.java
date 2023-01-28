package com.ttb.onboardingmicroservice.models.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Requested customer does not exist")
public class CustomerNotFoundException extends RuntimeException {

}
