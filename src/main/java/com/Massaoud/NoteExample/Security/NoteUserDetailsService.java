package com.Massaoud.NoteExample.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.Massaoud.NoteExample.Models.User;
import com.Massaoud.NoteExample.Repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class NoteUserDetailsService implements UserDetailsService{

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
      User user =   userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found with email:"+email));

        return new NoteUserDetails(user);
    }
    
}
