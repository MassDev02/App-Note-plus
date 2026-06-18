package com.Massaoud.NoteExample.Services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Massaoud.NoteExample.Dto.RegisterRequest;
import com.Massaoud.NoteExample.Dto.UserDto;
import com.Massaoud.NoteExample.Dto.UserResponseDto;
import com.Massaoud.NoteExample.Models.User;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import com.Massaoud.NoteExample.Config.SecurityConfig;

@Service
//@AllArgsConstructor
@RequiredArgsConstructor
public class UserMapper {
    private final SecurityConfig securityConfig;


    public User toUser(RegisterRequest dto){
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setPassword(securityConfig.passwordEncoder().encode(dto.getPassword()));

        return user;
    }

    public User toUserDto(UserDto dto){
        User user = new User();
        user.setUserName(dto.userName());
        user.setEmail(dto.email());
        user.setPassword(securityConfig.passwordEncoder().encode(dto.password()));

        return user;
    }


    public UserResponseDto toUserResponseDto(User user){
        return new UserResponseDto(
            user.getId(),
            user.getUserName(),
            user.getCreatedAt().toLocalDate()
        );
    }

    public UserDto toUserDto(User user){
        return new UserDto(
            user.getUserName(),
            user.getEmail(),
            user.getPassword()
        );
    }
}
