package com.example.webservices.restful_webservices.advices;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.webservices.restful_webservices.exceptions.ResourceNotFoundException;

@RestControllerAdvice
// all the defined controllers exception can be handled with this exception class
public class GlobalExceptionHandler {
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handlerResourceNotFound(ResourceNotFoundException exception) {
		//return new ResponseEntity<>("Resource not found",HttpStatus.NOT_FOUND);
		
		ApiError apiError=ApiError.builder()
			.status(HttpStatus.NOT_FOUND)
			.message(exception.getMessage())
			.build();
		return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
	}
	//this will handle all the errors combined and give result containing all the possible errors
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleInternalServerError(Exception exception){
		ApiError apiError=ApiError.builder()
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.message(exception.getMessage())
				.build();
			return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
		
			
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleInputValidationErrors(MethodArgumentNotValidException exception){
	}
}
