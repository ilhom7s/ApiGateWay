package com.example.gateway.constants;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;

public final class Constants {
    public static final String ERROR_MESSAGE = "Service Unavailable";
    public static final int HTTP_STATUS = HttpStatus.SERVICE_UNAVAILABLE.value();
    public static final String HEADER = "X-Correlation-Id";
    public static final int CORRELATION_ID_FILTER_ORDER = Ordered.HIGHEST_PRECEDENCE;
    public static final int LOGGING_FILTER_ORDER = CORRELATION_ID_FILTER_ORDER + 1;
}
