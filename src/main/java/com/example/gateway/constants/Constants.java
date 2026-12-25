package com.example.gateway.constants;

import org.springframework.http.HttpStatus;

public class Constants {
    public static final String ERROR_MESSAGE = "Service Unavailable";
    public static final int HTTP_STATUS = HttpStatus.SERVICE_UNAVAILABLE.value();
    public static final String HEADER = "X-Correlation-Id";
}
