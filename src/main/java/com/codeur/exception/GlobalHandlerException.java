package com.codeur.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {
	
	
	@ExceptionHandler(UserExistException.class)
	public ResponseEntity<String> userExistsHandler(UserExistException exception){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception.getMessage());	
	}
	

}
