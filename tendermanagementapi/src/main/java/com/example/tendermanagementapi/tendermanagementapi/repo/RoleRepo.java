package com.example.tendermanagementapi.tendermanagementapi.repo;

import com.example.tendermanagementapi.tendermanagementapi.model.RoleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepo extends JpaRepository<RoleModel, Integer> {
}
