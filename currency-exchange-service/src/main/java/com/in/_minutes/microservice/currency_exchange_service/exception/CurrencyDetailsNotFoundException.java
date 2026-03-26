package com.in._minutes.microservice.currency_exchange_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code =HttpStatus.NOT_FOUND)
public class CurrencyDetailsNotFoundException extends RuntimeException {

	public CurrencyDetailsNotFoundException(String msg) {
		super(msg);
		
	}
	
	

}
