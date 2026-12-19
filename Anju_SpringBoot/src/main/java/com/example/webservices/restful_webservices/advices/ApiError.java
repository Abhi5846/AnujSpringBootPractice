package com.example.webservices.restful_webservices.advices;

import org.springframework.data.jpa.repository.query.JpqlParser.Date_time_timestamp_literalContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import lombok.Data;
@Data
// so that we can add getters and setters everywhere.
//adding commnent
//for trail branch
public class ApiError {
	private Date_time_timestamp_literalContext DateTime;
	private String messageString;
	private HttpStatus httpStatus;
	public static ResponseEntity<ApiError> builder() {
		// TODO Auto-generated method stub
		return null;
	}

}
