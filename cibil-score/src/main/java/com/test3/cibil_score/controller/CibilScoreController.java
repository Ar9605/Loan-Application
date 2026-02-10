package com.test3.cibil_score.controller;


import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/cibil")
@Slf4j 
public class CibilScoreController {

    @GetMapping("/{panCardNumber}")
    public int getCibilScore(@PathVariable String panCardNumber) {
        log.info("Calculating score for PAN: {}", panCardNumber);
        
        return new Random().nextInt(600) + 300; 
    }
}