package com.example.exception;

public class RsourceNotFoundException extends RuntimeException{
    public RsourceNotFoundException(String message){
        super(message);
    }
}
