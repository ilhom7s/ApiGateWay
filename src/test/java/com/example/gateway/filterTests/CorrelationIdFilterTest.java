package com.example.gateway.filterTests;
import com.example.gateway.constants.Constants;
import com.example.gateway.filter.CorrelationIdFilter;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

public class CorrelationIdFilterTest {
    private final CorrelationIdFilter filter = new CorrelationIdFilter();
    private final AtomicReference<ServerWebExchange> forwarded = new AtomicReference<>();
    private final GatewayFilterChain chain = exchange -> {
        forwarded.set(exchange);
        return Mono.empty();
    };
    @Test
    void generateUuidWhileMissing(){
        MockServerWebExchange exchange = MockServerWebExchange.from(MockServerHttpRequest.get("/api/v1/files").build());
        StepVerifier.create(filter.filter(exchange,chain)).verifyComplete();
        String id = forwarded.get().getRequest().getHeaders().getFirst(Constants.HEADER);
        assertThat(id).isNotBlank();
        assertThatCode(()-> UUID.fromString(id)).doesNotThrowAnyException();
    }
    @Test
    void keepIncomingHeader(){
        MockServerWebExchange exchange = MockServerWebExchange.from(MockServerHttpRequest.get("/api/v1/files").header(Constants.HEADER,"abc-123").build());
        StepVerifier.create(filter.filter(exchange,chain)).verifyComplete();
        String id = forwarded.get().getRequest().getHeaders().getFirst(Constants.HEADER);
        assertThat(id).isEqualTo("abc-123");
    }
    @Test
    void generateIdWhenHeaderIsBlank(){
        MockServerWebExchange exchange = MockServerWebExchange.from(MockServerHttpRequest.get("/api/v1/files").header(Constants.HEADER,"").build());
        StepVerifier.create(filter.filter(exchange,chain)).verifyComplete();
        assertThatCode(()->UUID.fromString(forwarded.get().getRequest().getHeaders().getFirst(Constants.HEADER))).doesNotThrowAnyException();
    }
}
