package com.micron.vehicles.exception;

public class UsernamePersitedException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    public UsernamePersitedException(String msg) {
        super(msg);
    }
}
