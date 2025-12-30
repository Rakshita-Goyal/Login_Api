package org.example.dto;


import jakarta.validation.constraints.NotBlank;


public class LoginRequest {

    @NotBlank(message = "Name is mandatory")
private String username;

    public @NotBlank(message = "Name is mandatory") String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank(message = "Name is mandatory") String username) {
        this.username = username;
    }

    @NotBlank(message = "Name is mandatory")
private String password;

    public @NotBlank(message = "Name is mandatory") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "Name is mandatory") String password) {
        this.password = password;
    }
}
