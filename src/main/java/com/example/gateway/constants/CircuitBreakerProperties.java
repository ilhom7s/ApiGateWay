package com.example.gateway.constants;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "circuit-breaker")
public record CircuitBreakerProperties(
        int slidingWindowSize, float failureRateThreshold,
        Duration waitDurationInOpen, int permittedNumberInHalfOpen,
        Duration timeOutDuration){

}
