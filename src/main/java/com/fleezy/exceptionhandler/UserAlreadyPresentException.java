package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class UserAlreadyPresentException extends FleetException {
    private static final long serialVersionUID = 4935781605729610832L;

	public UserAlreadyPresentException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
