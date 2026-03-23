package com.shopsphere.dto;
import jakarta.validation.constraints.*;
public class LoginRequest {
    @Email @NotBlank private String email;
    @NotBlank private String password;
    public LoginRequest() {}
    public LoginRequest(String email, String password) { this.email = email; this.password = password; }
    public String getEmail() { return email; } public void setEmail(String v) { email = v; }
    public String getPassword() { return password; } public void setPassword(String v) { password = v; }
}
