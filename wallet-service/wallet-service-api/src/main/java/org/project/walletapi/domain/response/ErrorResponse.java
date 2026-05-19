package org.project.walletapi.domain.response;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;
import java.util.List;

@Value
@Builder
public class ErrorResponse {
    int status;
    String error;
    String message;
    Instant timestamp;
    List<ValidationErrorResponse> detailsErrors;
}
