package com.ems.employeeManagement.exception;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String emailAddress) {
        super("Email address already exists: " + emailAddress);
    }
}
