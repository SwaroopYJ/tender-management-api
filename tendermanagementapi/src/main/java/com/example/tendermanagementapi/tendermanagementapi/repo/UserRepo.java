package com.example.tendermanagementapi.tendermanagementapi.repo;

import com.example.tendermanagementapi.tendermanagementapi.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<UserModel, Integer> {

    UserModel findByEmail(String email);
}
