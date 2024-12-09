package com.swifta.core.errors;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.Date;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionErrorResponse {
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Date timestamp;
    private String statusCode;
    private String responseCode;
    private String error;
    private String message;
}
