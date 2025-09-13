package com.example.apigateway.entity;

import com.example.apigateway.enumeration.Role;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role roles;

}
