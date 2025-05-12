package com.sametkeskin.ecommerceapi.exception;

public class NotAuthorizedException extends RuntimeException {
    public NotAuthorizedException(String message) {
        super(message, null, false, false);
    }
}
