package com.example.spring_security.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;

public class Snippet {
	@KafkaListener(
	  topics = "order-topic",
	  containerFactory = "kafkaListenerContainerFactory"
	)
	public void consume(Object message, Acknowledgment ack) {
	    process(message);
	    ack.acknowledge();
	}
	
}

