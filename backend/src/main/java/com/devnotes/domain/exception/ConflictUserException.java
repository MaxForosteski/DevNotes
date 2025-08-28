package com.devnotes.domain.exception;

public class ConflictUserException extends RuntimeException {
    public ConflictUserException(String message) {
        super(message);
    }
}
