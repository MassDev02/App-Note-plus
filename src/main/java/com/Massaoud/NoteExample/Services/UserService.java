package com.Massaoud.NoteExample.Services;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.Massaoud.NoteExample.Dto.AuthResponse;
import com.Massaoud.NoteExample.Dto.LoginRequest;
import com.Massaoud.NoteExample.Dto.RegisterRequest;
import com.Massaoud.NoteExample.Dto.UserDto;
import com.Massaoud.NoteExample.Dto.UserResponseDto;
import com.Massaoud.NoteExample.Models.User;
import com.Massaoud.NoteExample.Repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final UserMapper userMapper;
    private final AuthenticationService authenticationService;

    // public UserService(UserRepository repository, UserMapper userMapper) {
    //     this.repository = repository;
    //     this.userMapper = userMapper;
    // }

    public ResponseEntity<AuthResponse> registeruser(
        RegisterRequest registerRequest
    ){
        User user = userMapper.toUser(registerRequest);
        repository.save(user);
        // return userMapper.toUserResponseDto(savedUser);

        UserDetails userDetails = authenticationService.authenticate(
            registerRequest.getEmail(),
            registerRequest.getPassword()
        );

       String tokenValue = authenticationService.generateToken(userDetails);
       AuthResponse authResponse = AuthResponse.builder()
                    .token(tokenValue)
                    .expiresIn(84000)
                    .build();

        return ResponseEntity.ok(authResponse);

    }


    public ResponseEntity<AuthResponse> login (
         LoginRequest loginRequest
    ){
        UserDetails userDetails = authenticationService.authenticate(
            loginRequest.getEmail(),
            loginRequest.getPassword()
        );

       String tokenValue = authenticationService.generateToken(userDetails);
       AuthResponse authResponse = AuthResponse.builder()
                    .token(tokenValue)
                    .expiresIn(84000)
                    .build();

        return ResponseEntity.ok(authResponse);
    }

    public List<UserResponseDto> listUsers() {
        return repository.findAll()
            .stream()
            .map(userMapper::toUserResponseDto)
            .toList();
    }
    
}
