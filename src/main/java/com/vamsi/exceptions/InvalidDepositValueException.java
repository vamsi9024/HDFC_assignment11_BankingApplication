package com.vamsi.exceptions;

public class InvalidDepositValueException extends RuntimeException{

    public InvalidDepositValueException(String msg){
        super(msg);
    }
}
