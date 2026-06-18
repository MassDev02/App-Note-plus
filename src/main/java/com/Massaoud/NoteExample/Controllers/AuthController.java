package com.Massaoud.NoteExample.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Massaoud.NoteExample.Dto.AuthResponse;
import com.Massaoud.NoteExample.Dto.LoginRequest;
import com.Massaoud.NoteExample.Dto.RegisterRequest;
import com.Massaoud.NoteExample.Dto.UserDto;
import com.Massaoud.NoteExample.Dto.UserResponseDto;
import com.Massaoud.NoteExample.Services.AuthenticationService;
import com.Massaoud.NoteExample.Services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path="/api/vi/auth")
@RequiredArgsConstructor
public class AuthController {
    //private final AuthenticationService authenticationService;
    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registeruser(
        @RequestBody RegisterRequest registerRequest
    ){
        return userService.registeruser(registerRequest);
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login (
        @RequestBody LoginRequest loginRequest
    ){
        return userService.login(loginRequest);
    //     UserDetails userDetails = authenticationService.authenticate(
    //         loginRequest.getEmail(),
    //         loginRequest.getPassword()
    //     );

    //    String tokenValue = authenticationService.generateToken(userDetails);
    //    AuthResponse authResponse = AuthResponse.builder()
    //                 .token(tokenValue)
    //                 .expiresIn(84000)
    //                 .build();

    //     return ResponseEntity.ok(authResponse);
    }
}
