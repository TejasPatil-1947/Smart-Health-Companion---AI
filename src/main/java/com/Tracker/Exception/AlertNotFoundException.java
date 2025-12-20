package com.Tracker.Exception;

public class AlertNotFoundException extends RuntimeException{
    public AlertNotFoundException(String msg){
        super(msg);
    }
}
