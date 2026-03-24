package com.homepage.initialize.exception;

public class MissingHomePageNoteException extends RuntimeException {
    public MissingHomePageNoteException(Long homePageNoteId) {
        super("Home Page Note with ID " + homePageNoteId + " does not exist");
    }
}
