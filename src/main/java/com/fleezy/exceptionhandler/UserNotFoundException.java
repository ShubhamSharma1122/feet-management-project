package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends FleetException {
    private static final long serialVersionUID = -4810055069940168161L;

	public UserNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
