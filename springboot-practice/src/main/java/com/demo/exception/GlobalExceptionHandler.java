package com.demo.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.demo.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ApiResponse handleResourceNotFoundException(ResourceNotFoundException ex) {
		ApiResponse response = new ApiResponse();
		response.setMessage(ex.getMessage());
		response.setData(null);
		return response;
	}
}
