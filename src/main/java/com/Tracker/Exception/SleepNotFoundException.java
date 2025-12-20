package com.Tracker.Exception;

public class SleepNotFoundException extends RuntimeException{
    public SleepNotFoundException(String mgs){
        super(mgs);
    }
}
