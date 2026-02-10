package com.test3.api_gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
public class LoggingFilter {
    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    @Bean
    @Order(-1)
    public GlobalFilter globalLogger() {
        return (exchange, chain) -> {
            log.info("Incoming Request: {}", exchange.getRequest().getPath());
            return chain.filter(exchange).doOnSuccess(v -> 
                log.info("Response Status: {}", exchange.getResponse().getStatusCode())
            );
        };
    }
}