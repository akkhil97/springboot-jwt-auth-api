package com.akkhil97.jwtapi.controller;

import com.akkhil97.jwtapi.entity.AppUser;
import com.akkhil97.jwtapi.service.AuthService;
import com.akkhil97.jwtapi.config.TokenBlacklistService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    // ⭐ FIX — Inject bean
    @Autowired
    private TokenBlacklistService blacklistService;


    @PostMapping("/register")
    public String register(@RequestBody AppUser user){
        return service.register(user);
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody AppUser req){
        return service.login(req);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);
            blacklistService.blacklistToken(token);

            return ResponseEntity.ok("Logged out successfully");
        }

        return ResponseEntity.badRequest().body("No token found");
    }
}