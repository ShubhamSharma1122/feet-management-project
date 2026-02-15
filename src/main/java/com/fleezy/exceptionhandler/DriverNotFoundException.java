package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class DriverNotFoundException extends FleetException {
    private static final long serialVersionUID = -3718838087319925230L;

	public DriverNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }



}
