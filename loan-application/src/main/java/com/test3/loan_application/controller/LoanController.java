package com.test3.loan_application.controller;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.test3.loan_application.model.LoanApplication;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/loan")
@Slf4j
public class LoanController {

    private final Map<Long, LoanApplication> repository = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping
    public LoanApplication createApplication(@RequestBody LoanApplication application) {
        application.setId(idCounter.incrementAndGet());
        
        log.info("Processing Loan for PAN: {}", application.getPanCardNumber());

        String cibilUrl = "http://cibil-score-service/cibil/" + application.getPanCardNumber();
        Integer score = restTemplate.getForObject(cibilUrl, Integer.class);

        log.info("Received Cibil Score: {}", score);

        if (score != null && score > 600) {
            application.setStatus("ACCEPTED");
        } else {
            application.setStatus("PENDING");
        }

        repository.put(application.getId(), application);
        return application;
    }
    @GetMapping("/{id}")
    public LoanApplication getApplication(@PathVariable Long id) {
        return repository.get(id);
    }
}