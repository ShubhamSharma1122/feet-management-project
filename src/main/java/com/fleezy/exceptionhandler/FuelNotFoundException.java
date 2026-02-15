package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class FuelNotFoundException extends FleetException {
    private static final long serialVersionUID = 7777049314431531741L;

	public FuelNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
