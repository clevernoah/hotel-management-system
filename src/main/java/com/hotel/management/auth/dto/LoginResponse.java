
package com.hotel.management.auth.dto;

public class LoginResponse {

    private String token;
    private String tokenType;
    private long expiresIn;
    private Integer userId;
    private String username;
    private String role;

    public LoginResponse(
            String token,
            long expiresIn,
            Integer userId,
            String username,
            String role) {

        this.token = token;
        this.tokenType = "Bearer";
        this.expiresIn = expiresIn;
        this.userId = userId;
        this.username = username;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public Integer getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
