package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class DriverDeletionException extends FleetException {
    private static final long serialVersionUID = -8975386255282270352L;

	public DriverDeletionException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
