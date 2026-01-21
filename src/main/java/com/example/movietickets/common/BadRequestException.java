package com.example.movietickets.common;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String msg) { super(msg); }
}
