package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class VehicleDeletionException extends FleetException {
    private static final long serialVersionUID = 5486467037080466105L;

	public VehicleDeletionException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }

}
