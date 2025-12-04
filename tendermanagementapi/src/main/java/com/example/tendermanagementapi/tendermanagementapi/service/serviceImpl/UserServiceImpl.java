package com.example.tendermanagementapi.tendermanagementapi.service.serviceImpl;

import com.example.tendermanagementapi.tendermanagementapi.model.UserModel;
import com.example.tendermanagementapi.tendermanagementapi.repo.UserRepo;
import com.example.tendermanagementapi.tendermanagementapi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepo userRepo;

    @Override
    public UserModel getUserByEmail(String email) {
        return userRepo.findByEmail(email);
    }
}
