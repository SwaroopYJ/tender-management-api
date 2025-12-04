package com.example.tendermanagementapi.tendermanagementapi.service.serviceImpl;


import com.example.tendermanagementapi.tendermanagementapi.model.UserModel;
import com.example.tendermanagementapi.tendermanagementapi.repo.UserRepo;
import com.example.tendermanagementapi.tendermanagementapi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoginService implements UserDetailsService {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel userModel = userRepo.findByEmail(username);
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + userModel.getRole().getRolename());
        return new User(userModel.getEmail(), userModel.getPassword(), List.of(authority));
    }


    private UserDetails buildUserForAuthentication(UserModel user, List<GrantedAuthority> auth){
        return new User(user.getEmail(), user.getPassword(), auth);
    }

    private List<GrantedAuthority> buildUserAuthority(String userRole){
        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(userRole));
        return authorities;
    }


}
