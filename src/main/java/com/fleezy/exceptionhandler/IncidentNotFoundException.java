package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class IncidentNotFoundException extends FleetException {
    private static final long serialVersionUID = -900009113748479607L;

	public IncidentNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
