
package com.resolveiq.dto;

public class LoginResponse {

    private String message;
    private String email;
    private String fullName;
    private String role;
    private boolean success;

    public LoginResponse() {
    }

    public LoginResponse(String message, String email,
            String fullName, String role, boolean success) {
        this.message = message;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    public boolean isSuccess() {
        return success;
    }
}
