package com.ecom.user_service.Exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String str){
        super(str);
    }
}
