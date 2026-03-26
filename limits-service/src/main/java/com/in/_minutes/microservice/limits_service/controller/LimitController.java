package com.in._minutes.microservice.limits_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.in._minutes.microservice.limits_service.bean.Limits;
import com.in._minutes.microservice.limits_service.configuration.LimitServiceConfiguration;

@RestController
public class LimitController {
	
	@Autowired
	private LimitServiceConfiguration config;
	
	@GetMapping("/limits")
	public Limits retrieveLimits() {
		
		//return new Limits(1, 1000);
		return new Limits(config.getMinimum(), config.getMaximum());
	}
}
