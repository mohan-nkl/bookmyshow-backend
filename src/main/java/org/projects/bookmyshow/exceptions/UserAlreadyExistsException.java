package org.projects.bookmyshow.exceptions;

public class UserAlreadyExistsException extends Exception {
    public UserAlreadyExistsException(String exceptionMessage) {
        super(exceptionMessage);
    }
}
