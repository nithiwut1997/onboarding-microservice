package com.ttb.onboardingmicroservice.models.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.UNPROCESSABLE_ENTITY, reason = "Invalid request")
public class CustomerUnprocessableException extends RuntimeException {

}
