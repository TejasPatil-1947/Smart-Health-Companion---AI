package com.Tracker.Exception;

public class UserIdNotFoundException extends RuntimeException{

    public UserIdNotFoundException(String message){
        super(message);
    }

}
