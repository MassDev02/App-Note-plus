package com.Massaoud.NoteExample.Services.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.Massaoud.NoteExample.Services.AuthenticationService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AUthenticationServiceImpl implements AuthenticationService {

    

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    @org.springframework.beans.factory.annotation.Value("${jwt.secret}")
    private String secretKey;

    private final Long jwtExpiryMs = 86400000L;

    @Override
    public UserDetails authenticate(String email, String password) {
        // TODO Auto-generated method stub
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(email, password)
        );
        return userDetailsService.loadUserByUsername(email);
       
    }

    @Override
    public String generateToken(UserDetails userDetails) {
        // TODO Auto-generated method stub
        Map<String, Object> claims = new HashMap<>();
        return Jwts.builder()
            .claims(claims)
            .subject(userDetails.getUsername())
            .issuedAt(new Date(System.currentTimeMillis()))
            .expiration(new Date(System.currentTimeMillis()+jwtExpiryMs))
            .signWith(getSigninKey())
            .compact();
    }

    @Override
    public UserDetails validationToken(String token) {
        // TODO Auto-generated method stub
        String username = extractUsername(token);
        return userDetailsService.loadUserByUsername(username);
    }

    
    private String extractUsername(String token){
       Claims claims =  Jwts.parser()
            .verifyWith(getSigninKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
        return claims.getSubject();
    }
    private SecretKey getSigninKey(){
        byte[] keyBytes = secretKey.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }
    
}
