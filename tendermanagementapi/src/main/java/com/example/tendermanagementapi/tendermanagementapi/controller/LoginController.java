package com.example.tendermanagementapi.tendermanagementapi.controller;

import com.example.tendermanagementapi.tendermanagementapi.dto.LoginDto;
import com.example.tendermanagementapi.tendermanagementapi.security.JwtUtility;
import com.example.tendermanagementapi.tendermanagementapi.service.serviceImpl.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private LoginService loginService;
    @Autowired
    private JwtUtility jwtUtility;

    @PostMapping("/login")
    public Object authenticateUser(@RequestBody LoginDto authenticationRequest) throws Exception{

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail(),authenticationRequest.getPassword()));
        UserDetails user = loginService.loadUserByUsername(authenticationRequest.getEmail());
        String token = jwtUtility.generateToken(user.getUsername());

        return token;

    }
}
