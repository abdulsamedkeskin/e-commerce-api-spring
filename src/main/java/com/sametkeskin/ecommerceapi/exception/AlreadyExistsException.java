package com.sametkeskin.ecommerceapi.exception;

public class AlreadyExistsException extends RuntimeException {
    public AlreadyExistsException(String message) {
        super(message, null, false, false);
    }
}
