package com.productapp.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleProductNotFound(ProductNotFoundException ex){
		ErrorResponse error=new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value(),LocalDateTime.now() );
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

}
