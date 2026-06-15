package com.example.book.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String errorCode, String messageType, String message){
        super(message);
    }
}
