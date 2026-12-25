package com.example.gateway.config;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.circuitbreaker.resilience4j.ReactiveResilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.Duration;
@Configuration
public class ResilienceConfig {
    @Value("${circuitBreaker.sliding-window-size}")
    private int slidingWindowSize;
    @Value("${circuitBreaker.failure-rate-threshold}")
    private float failureRate;
    @Value("${circuitBreaker.wait-duration-in-open}")
    private long waitDuration;
    @Value("${circuitBreaker.permitted-number-in-half-open}")
    private int permittedNumberOfCallsInHalfOpen;
    @Value("${circuitBreaker.time-out-duration-minutes}")
    private long timeOutDurationMinutes;

    @Bean
    public Customizer<ReactiveResilience4JCircuitBreakerFactory> defaultCircuitBreaker() {
        return factory -> factory.configureDefault(id -> new Resilience4JConfigBuilder(id)
                .circuitBreakerConfig(CircuitBreakerConfig.custom()
                        .slidingWindowSize(slidingWindowSize)
                        .failureRateThreshold(failureRate)
                        .waitDurationInOpenState(Duration.ofMinutes(waitDuration))
                        .permittedNumberOfCallsInHalfOpenState(permittedNumberOfCallsInHalfOpen)
                        .build())
                .timeLimiterConfig(TimeLimiterConfig.custom()
                        .timeoutDuration(Duration.ofMinutes(timeOutDurationMinutes))
                        .build())
                .build());
    }
}
