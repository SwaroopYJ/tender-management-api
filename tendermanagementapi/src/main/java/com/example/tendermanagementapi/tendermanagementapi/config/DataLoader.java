package com.example.tendermanagementapi.tendermanagementapi.config;

import com.example.tendermanagementapi.tendermanagementapi.model.RoleModel;
import com.example.tendermanagementapi.tendermanagementapi.model.UserModel;
import com.example.tendermanagementapi.tendermanagementapi.repo.RoleRepo;
import com.example.tendermanagementapi.tendermanagementapi.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements ApplicationRunner {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleRepo roleRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public void run(ApplicationArguments args) throws Exception {

        System.out.println("🔥 Creating Roles...");

        RoleModel bidder = RoleModel.builder().rolename("BIDDER").build();
        RoleModel approver = RoleModel.builder().rolename("APPROVER").build();

        roleRepo.saveAll(List.of(bidder, approver));
        System.out.println("🔥 Creating Users...");

        userRepo.save(UserModel.builder().username("bidder1").companyName("companyOne").password(passwordEncoder.encode("bidder123$")).email("bidderemail@gmail.com").role(bidder).build());
        //userRepo.save(UserModel.builder().username("bidder2").companyName("companyTwo").password(passwordEncoder.encode("bidder789$")).email("bidderemail2@gmail.com").role(bidder).build());
        userRepo.save(UserModel.builder().username("approver").companyName("defaultCompany").password(passwordEncoder.encode("approver123$")).email("approveremail@gmail.com").role(approver).build());

        System.out.println("✅ DataLoader Complete!");
        
    }
}
