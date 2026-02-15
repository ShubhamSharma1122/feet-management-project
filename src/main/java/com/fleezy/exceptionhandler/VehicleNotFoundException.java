package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class VehicleNotFoundException extends FleetException {
    private static final long serialVersionUID = -85836222918573809L;

	public VehicleNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
