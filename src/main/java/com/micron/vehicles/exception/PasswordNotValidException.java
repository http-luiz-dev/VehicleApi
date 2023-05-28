package com.micron.vehicles.exception;

public class PasswordNotValidException extends RuntimeException {

    public PasswordNotValidException(String message){
        super(message);
    }
}
