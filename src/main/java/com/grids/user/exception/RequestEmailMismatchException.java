package com.grids.user.exception;

public class RequestEmailMismatchException extends RuntimeException {
    public RequestEmailMismatchException(String message) {
        super(message);
    }
}
