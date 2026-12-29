package com.example.gateway.filter;
import com.example.gateway.constants.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.util.UUID;

@Component
@Slf4j
public class CorrelationIdFilter implements GlobalFilter, Ordered {


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String correlationId = exchange.getRequest().getHeaders().getFirst(Constants.HEADER);
        if (correlationId == null || correlationId.isBlank()) {
            correlationId = UUID.randomUUID().toString();
            log.debug("Сгенерирован correlationId={}", correlationId);
        }else {
            log.debug("Получен correlationId={}", correlationId);
        }

        ServerHttpRequest request = exchange.getRequest().mutate()
                .header(Constants.HEADER, correlationId)
                .build();
        exchange.getResponse().getHeaders().set(Constants.HEADER, correlationId);

        return chain.filter(exchange.mutate().request(request).build());
    }

    @Override
    public int getOrder() {
        return Constants.CORRELATION_ID_FILTER_ORDER;
    }
}
