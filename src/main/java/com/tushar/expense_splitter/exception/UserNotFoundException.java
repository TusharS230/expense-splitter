package com.tushar.expense_splitter.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {

        super("User not found with id: " + id);
    }
}
