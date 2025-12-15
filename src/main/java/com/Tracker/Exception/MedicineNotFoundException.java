package com.Tracker.Exception;

public class MedicineNotFoundException extends RuntimeException{

    public MedicineNotFoundException(String msg){
        super(msg);
    }
}
