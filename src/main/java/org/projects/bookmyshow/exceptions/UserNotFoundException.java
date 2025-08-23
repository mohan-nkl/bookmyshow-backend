package org.projects.bookmyshow.exceptions;

public class UserNotFoundException extends Exception {
    public UserNotFoundException(String exceptionMessage) {
        super(exceptionMessage);
    }
}
