package com.bankapp.exception;

public class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException(String m){super(m);}
}
