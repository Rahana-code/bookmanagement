package com.example.spring_book.exception;

public class BookValidationException extends RuntimeException {

    public BookValidationException(String message) {
        super(message);
    }
}