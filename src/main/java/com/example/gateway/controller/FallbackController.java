package com.example.gateway.controller;
import com.example.gateway.constants.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import java.time.Instant;
import java.util.Map;
@RestController
@RequestMapping(value = "/fallback",method = {RequestMethod.GET,RequestMethod.POST})
@Slf4j
public class FallbackController {

    @RequestMapping("/{service}")
    public Mono<ResponseEntity<Map<String, Object>>> fallback(@PathVariable String service) {
        Map<String, Object> body = Map.of(
                "timestamp", Instant.now().toString(),
                "status", Constants.HTTP_STATUS,
                "error", Constants.ERROR_MESSAGE,
                "message", String.format("Сервис %s временно недоступен попробуйте позже",service)
        );
        log.warn("Fallback сработал  для  сервиса={}", service);
        return Mono.just(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body));
    }
}
