package com.LocalMind.LocalMind.exception;

public class UserNotFoundException extends RuntimeException {
	public UserNotFoundException() {
		super("No User Found");
	}

	public UserNotFoundException(long id) {
		super("No User Found with ID: " + id);
	}
}