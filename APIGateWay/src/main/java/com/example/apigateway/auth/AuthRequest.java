package com.example.apigateway.auth;

import com.example.apigateway.enumeration.Gender;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
public class AuthRequest {


    private String firstName;
    private String lastName;
    private String patronymic;
    private LocalDate birthDate;
    private Gender gender;
    private String email;
    private String password;

}
