package com.lms.dto;

import lombok.Setter;



public class UserAuthResponse {

    private boolean success;
    private String email;
    private String message;
    private Role role;



    public UserAuthResponse() {
    }


    public UserAuthResponse(boolean success, String email, String message) {
        this.success = success;
        this.email = email;
        this.message = message;
    }

    public UserAuthResponse(boolean success, String email, String message, Role role) {
        this.success = success;
        this.email = email;
        this.message = message;
        this.role = role;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "UserAuthResponse{" +
                "success=" + success +
                ", email='" + email + '\'' +
                ", message='" + message + '\'' +
                ", role=" + role +
                '}';
    }
}
