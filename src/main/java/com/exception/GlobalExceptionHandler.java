package com.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(PatientAlreadyExistsException.class)
	public  ResponseEntity<String> handlePatientAlreadyExistsException(PatientAlreadyExistsException exception) {
       return   ResponseEntity
    		   .status(HttpStatus.CONFLICT)
    		   .body(exception.getMessage());
	}
	
	@ExceptionHandler(PatientNotFoundException.class)
	public ResponseEntity<String> handlePatientNotFoundException(PatientNotFoundException exception) {
		return ResponseEntity
			   .status(HttpStatus.NOT_FOUND)
			   .body(exception.getMessage());
	}
}
