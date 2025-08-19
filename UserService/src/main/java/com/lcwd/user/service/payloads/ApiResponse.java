package com.lcwd.user.service.payloads;

import org.springframework.http.HttpStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse {
    private String message;
    private boolean success;
    private HttpStatus status;

    // Custom constructor with only message and success
    public ApiResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
        this.status = null; // Or set a default status if needed
    }
}
