package com.example.gateway.controllerTest;

import com.example.gateway.constants.Constants;
import com.example.gateway.controller.FallbackController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
@ExtendWith(OutputCaptureExtension.class)
public class FallBackControllerTest {
    private final WebTestClient webTestClient = WebTestClient.bindToController(new FallbackController()).build();
    @Test
    void getReturns503WithBody(){
        webTestClient.get().uri("/fallback/rest-i-convert")
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.SERVICE_UNAVAILABLE)
                .expectBody()
                .jsonPath("$.status").isEqualTo(Constants.HTTP_STATUS)
                .jsonPath("$.error").isEqualTo(Constants.ERROR_MESSAGE)
                .jsonPath("$.message").value(containsString("rest-i-convert"))
                .jsonPath("$.timestamp").isNotEmpty();
    }
    @Test
    void postAlsoReturn503(){
        webTestClient.post().uri("/fallback/rest-i-convert")
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
    }
    @Test
    void logFallBackServiceName(CapturedOutput output){
        webTestClient.get().uri("/fallback/rest-i-convert")
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
        assertThat(output).contains("WARN").contains("rest-i-convert");
    }


}
