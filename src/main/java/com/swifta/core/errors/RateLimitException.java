package com.swifta.core.errors;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
public class RateLimitException extends RuntimeException {

    private String responseMessage;

    public RateLimitException(String responseMessage) {
        super(responseMessage);
    }

    public RateLimitException(String responseCode, Throwable cause) {
        super(responseCode, cause);
    }


}
