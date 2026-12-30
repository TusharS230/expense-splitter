package com.tushar.expense_splitter.exception;

public class GroupNotFoundException extends RuntimeException {
    public GroupNotFoundException(Long id) {

        super("Group not found with id: " + id);
    }
}
