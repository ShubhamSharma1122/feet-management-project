package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class DriverAlreadyPresentException extends FleetException {

    private static final long serialVersionUID = 5898789972888503283L;

	public DriverAlreadyPresentException(String message)
    {
        super(message,HttpStatus.NOT_FOUND);
    }

}
