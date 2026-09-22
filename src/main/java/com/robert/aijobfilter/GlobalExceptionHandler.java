package com.robert.aijobfilter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> notFound(ResourceNotFoundException ex){
		ApiError error = new ApiError(
				HttpStatus.NOT_FOUND.value(),
				"Not Found",
				ex.getMessage()
				);
			return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);	
	}
	
	@ExceptionHandler(JobProcessingException.class)
	public ResponseEntity<ApiError> processingError(JobProcessingException ex){
		ApiError error = new ApiError(
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Processing Error",
				ex.getMessage()
				);
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> globalException(Exception ex){
		ApiError error = new ApiError(
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Server Error",
				"An unexpected error occured."
				);
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR );
	}
			
}
