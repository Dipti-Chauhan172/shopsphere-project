package com.shopsphere.dto;

public class AuthResponse {
    private String token, userId, name, email, role;
    public AuthResponse() {}
    public AuthResponse(String token, String userId, String name, String email, String role) {
        this.token = token; this.userId = userId; this.name = name; this.email = email; this.role = role;
    }
    public String getToken() { return token; } public void setToken(String v) { token = v; }
    public String getUserId() { return userId; } public void setUserId(String v) { userId = v; }
    public String getName() { return name; } public void setName(String v) { name = v; }
    public String getEmail() { return email; } public void setEmail(String v) { email = v; }
    public String getRole() { return role; } public void setRole(String v) { role = v; }
}
