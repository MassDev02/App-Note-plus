package com.Massaoud.NoteExample.Controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Massaoud.NoteExample.Dto.UserDto;
import com.Massaoud.NoteExample.Dto.UserResponseDto;
import com.Massaoud.NoteExample.Services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api/vi/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    

    // @PostMapping("/register")
    // public UserResponseDto registeruser(
    //     @RequestBody UserDto dto
    // ){
    //     return userService.registeruser(dto);
    // }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> listUsers(){
        return ResponseEntity.ok(userService.listUsers());
    }
}
