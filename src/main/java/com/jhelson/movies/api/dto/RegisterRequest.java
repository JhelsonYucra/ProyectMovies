package com.jhelson.movies.api.dto;

import com.jhelson.movies.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterRequest {
    @Email @NotBlank
    private String email;
    @NotBlank
    private String password;
    private Role role = Role.USER;

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(Role role) { this.role = role; }
}
