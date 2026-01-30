package com.lms.dto;

public class AuthResponseDto {

        private boolean success;
        private String message;
        private String token;
        private String type;
        private long expiresln;
        private Role role;
        public AuthResponseDto() {
        }

    public AuthResponseDto(String message) {
        this.message = message;
    }

    public AuthResponseDto(String token, Role role) {
        this.token = token;
        this.role = role;
    }

    public AuthResponseDto(boolean success, String message, String token, String type, long expiresln) {
            this.success = success;
            this.message = message;
            this.token = token;
            this.type = type;
            this.expiresln = expiresln;
        }

        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public long getExpiresln() {
            return expiresln;
        }

        public void setExpiresln(long expiresln) {
            this.expiresln = expiresln;
        }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
