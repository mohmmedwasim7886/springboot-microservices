package com.in._minutes.microservice.currency_exchange_service.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.in._minutes.microservice.currency_exchange_service.entity.CurrencyExchange;
import com.in._minutes.microservice.currency_exchange_service.exception.CurrencyDetailsNotFoundException;
import com.in._minutes.microservice.currency_exchange_service.repository.CurrencyExchangeRepository;
import com.in._minutes.microservice.currency_exchange_service.service.CurrencyExchangeService;



@Service
public class CurrencyExchangeServiceImpl implements CurrencyExchangeService {
	
	@Autowired
	CurrencyExchangeRepository currencyRepository;



	@Override
	public CurrencyExchange getCurrencyExchange(String from, String to) throws CurrencyDetailsNotFoundException {
		// TODO Auto-generated method stub
		
		CurrencyExchange currencyExchange=currencyRepository.findByFromAndTo(from,to);
		if(currencyExchange==null) {
			throw new CurrencyDetailsNotFoundException("currency details not found");
		}
		return currencyExchange;
	}

}
