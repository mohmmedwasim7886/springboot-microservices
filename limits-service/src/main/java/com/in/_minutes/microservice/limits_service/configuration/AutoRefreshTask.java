package com.in._minutes.microservice.limits_service.configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;

@Component
public class AutoRefreshTask {

    private final RestTemplate restTemplate = new RestTemplate();

    @Scheduled(fixedDelay = 5000) // every 5 sec
    public void refreshSelf() {
        try {
            String refreshUrl = "http://localhost:8080/actuator/refresh"; // limits-service URL
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<String> request = new HttpEntity<>(headers);
            String response = restTemplate.postForObject(refreshUrl, request, String.class);
            System.out.println("Refreshed limits-service: " + response);
        } catch (Exception e) {
            System.out.println("Refresh failed: " + e.getMessage());
        }
    }
}
