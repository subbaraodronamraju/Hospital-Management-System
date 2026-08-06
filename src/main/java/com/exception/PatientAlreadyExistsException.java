package com.exception;

@SuppressWarnings("serial")
public class PatientAlreadyExistsException extends RuntimeException {


	public PatientAlreadyExistsException(String message) {
		super(message);
	}
}
