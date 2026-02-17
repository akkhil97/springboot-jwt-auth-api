package com.akkhil97.jwtapi.config;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class TokenBlacklistService {

    private final Set<String> blacklist = new HashSet<>();

    // Add token to blacklist (logout)
    public void blacklistToken(String token){
        blacklist.add(token);
    }

    // Check if token is blacklisted
    public boolean isBlacklisted(String token){
        return blacklist.contains(token);
    }
}