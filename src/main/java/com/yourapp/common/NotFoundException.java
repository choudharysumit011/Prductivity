package com.yourapp.common;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String msg) { super(msg); }
}
