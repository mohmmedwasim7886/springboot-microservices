package com.in._minutes.microservice.currency_exchange_service.service;

import com.in._minutes.microservice.currency_exchange_service.entity.CurrencyExchange;
import com.in._minutes.microservice.currency_exchange_service.exception.CurrencyDetailsNotFoundException;

@FunctionalInterface
public interface CurrencyExchangeService {

	CurrencyExchange getCurrencyExchange(String from,String to) throws CurrencyDetailsNotFoundException;
	
}
