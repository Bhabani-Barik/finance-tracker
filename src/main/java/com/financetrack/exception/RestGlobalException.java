package com.financetrack.exception;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.financetrack.dto.response.ErrorResponseMessage;
import com.financetrack.utility.Constants;

@ControllerAdvice
public class RestGlobalException {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Object> customHandleException(ResourceNotFoundException ex) {
		List<String> details = new ArrayList<>();
		details.add("Error : Resource Not Found Exception");
		details.add("Detailed Message:" + ex.getLocalizedMessage());
		details.add("Timestamp:" + System.currentTimeMillis());
		ErrorResponseMessage error = new ErrorResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILURE, "NOT-FOUND",details);
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);	
	}

}
