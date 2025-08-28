package com.devnotes.domain.exception;

public class ConflictNoteException extends RuntimeException {
    public ConflictNoteException(String message) {
        super(message);
    }
}
