package com.example.tendermanagementapi.tendermanagementapi.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserModel {
    @Id
    @GeneratedValue(strategy  = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name="username")
    private String username;
    @Column(name = "companyname")
    private String companyName;
    @Column(name = "email", unique = true)
    private String email;
    @Column(name="password")
    private String password;
    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleModel role;

}
