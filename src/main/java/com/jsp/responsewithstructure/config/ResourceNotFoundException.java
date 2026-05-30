package com.jsp.responsewithstructure.config;

public class ResourceNotFoundException extends RuntimeException {
	public ResourceNotFoundException() {
	}

	public ResourceNotFoundException(String message) {
		super(message);
	}
}
