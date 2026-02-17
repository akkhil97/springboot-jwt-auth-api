package com.akkhil97.jwtapi.service;


import com.akkhil97.jwtapi.config.JwtUtil;
import com.akkhil97.jwtapi.entity.AppUser;
import com.akkhil97.jwtapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    @Autowired
    UserRepository repo;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtil jwt;

    public String register(AppUser user){
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
        return "Registered";
    }

    public Map<String,String> login(AppUser req){

        AppUser user = repo.findByUsername(req.getUsername())
                .orElseThrow();

        if(!encoder.matches(req.getPassword(), user.getPassword()))
            throw new RuntimeException("Bad credentials");

        String token =
                jwt.generateToken(req.getUsername());

        return Map.of("token", token);
    }
}