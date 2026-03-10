package com.example.ocr_integration.custom_exception;


public class ResourceNotFoundException extends RuntimeException {
    ResourceNotFoundException(String msg){
        super(msg);
    }
}
