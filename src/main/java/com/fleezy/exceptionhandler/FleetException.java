
package com.fleezy.exceptionhandler;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class FleetException extends RuntimeException {
    private static final long serialVersionUID = 3682654748093475228L;
	private final HttpStatus status;

    public FleetException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

}