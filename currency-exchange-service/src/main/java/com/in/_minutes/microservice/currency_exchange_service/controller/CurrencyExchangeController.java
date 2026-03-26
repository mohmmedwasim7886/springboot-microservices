package com.in._minutes.microservice.currency_exchange_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.in._minutes.microservice.currency_exchange_service.entity.CurrencyExchange;
import com.in._minutes.microservice.currency_exchange_service.service.CurrencyExchangeService;

@RestController
public class CurrencyExchangeController {

	
	@Autowired
	CurrencyExchangeService currencyExceahnge;
	
	@GetMapping("/currency-exchange/from/{from}/to/{to}")
	public CurrencyExchange retrieveExcahngeValues(@PathVariable String from,@PathVariable String to) {
		return currencyExceahnge.getCurrencyExchange(from, to);
	}
}
