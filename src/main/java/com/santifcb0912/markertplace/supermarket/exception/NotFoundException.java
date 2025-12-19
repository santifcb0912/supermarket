package com.santifcb0912.markertplace.supermarket.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message){
        super(message);//save message
    }
}
