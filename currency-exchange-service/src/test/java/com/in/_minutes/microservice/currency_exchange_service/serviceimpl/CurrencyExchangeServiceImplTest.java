package com.in._minutes.microservice.currency_exchange_service.serviceimpl;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.beans.factory.annotation.Autowired;

import com.in._minutes.microservice.currency_exchange_service.entity.CurrencyExchange;
import com.in._minutes.microservice.currency_exchange_service.exception.CurrencyDetailsNotFoundException;
import com.in._minutes.microservice.currency_exchange_service.repository.CurrencyExchangeRepository;

@RunWith(MockitoJUnitRunner.class)
public class CurrencyExchangeServiceImplTest {
	
	@Mock
	public CurrencyExchangeRepository currencyRepository;
	
	@Autowired
	CurrencyExchange currencyExchange;
	
	@InjectMocks
	private CurrencyExchangeServiceImpl currencyExchangeServiceImpl;
	
	@Test
	public void testGetCurrencyExcahnge_success() throws CurrencyDetailsNotFoundException{
		
		when(currencyRepository.findByFromAndTo("USD", "INR")).thenReturn(currencyExchange);
		
		CurrencyExchange result=currencyExchangeServiceImpl.getCurrencyExchange("USD", "INR");
		
		assertNotNull(result);
		
		
	}

}
