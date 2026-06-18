package com.Massaoud.NoteExample.Security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;

import com.Massaoud.NoteExample.Services.AuthenticationService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final AuthenticationService authenticationService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response, 
                                    FilterChain filterChain)
                                    throws ServletException, IOException {


        try{
            String token = extractToken(request);
            if(token != null){
                UserDetails userDetails = authenticationService.validationToken(token);
                
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    userDetails,
                    null,
                    userDetails.getAuthorities()
                );
                SecurityContextHolder.getContext().setAuthentication(authentication);

                if(userDetails instanceof NoteUserDetails){
                    request.setAttribute("userId", ((NoteUserDetails) userDetails).getId());
                }
            }
        } catch (Exception e) {
            // Just do note authenticate user
            log.warn("Receive invalid auth token");
        }

        filterChain.doFilter(request, response);

    }

        // TODO Auto-generated method stub
        

    private String extractToken(HttpServletRequest request){
        String bearerToken = request.getHeader("Authorization");
        if(bearerToken != null && bearerToken.startsWith("Bearer ") ){
            return bearerToken.substring(7);
        }
        return null;
    }
    
}
