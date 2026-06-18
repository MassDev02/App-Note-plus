package com.Massaoud.NoteExample.Services;


import org.springframework.security.core.userdetails.UserDetails;

public interface  AuthenticationService {
    UserDetails authenticate(String email, String password);
    String generateToken(UserDetails userDetails);

    UserDetails validationToken(String token);
}
