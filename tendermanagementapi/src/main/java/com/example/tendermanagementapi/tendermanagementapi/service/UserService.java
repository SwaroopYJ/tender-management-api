package com.example.tendermanagementapi.tendermanagementapi.service;

import com.example.tendermanagementapi.tendermanagementapi.model.UserModel;

import java.util.List;

public interface UserService {

    UserModel getUserByEmail(String email);


}
