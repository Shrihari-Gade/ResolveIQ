package com.resolveiq.dto;

import java.time.LocalDateTime;

public class ApiResponse {

    private String message;
    private boolean success;
    private LocalDateTime timestamp;

    public ApiResponse() {
    }

    public ApiResponse(String message, boolean success, LocalDateTime timestamp) {
        this.message = message;
        this.success = success;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}