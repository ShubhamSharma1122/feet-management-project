package com.fleezy.exceptionhandler;

import org.springframework.http.HttpStatus;

public class MaintenanceNotFoundException extends FleetException {
    private static final long serialVersionUID = -1573956265546582839L;

	public MaintenanceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
