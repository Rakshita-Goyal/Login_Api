package org.example.controller;

import org.example.dto.LoginRequest;
import org.example.dto.RegisterRequest;
import org.example.service.LoginService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class LoginController {
private final LoginService loginService;
public LoginController(LoginService loginService){
    this.loginService=loginService;
}
@PostMapping("/register")
public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest){
    loginService.register(registerRequest.getUsername(), registerRequest.getPassword());
    return ResponseEntity.status(HttpStatus.CREATED).body("user registered");

}
@PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){
loginService.login(loginRequest.getUsername(), loginRequest.getPassword());
    return ResponseEntity.status(HttpStatus.CREATED).body("login successful");
}

}
