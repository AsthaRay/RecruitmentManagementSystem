package com.example.Recruitment.Management.System.dto;

import com.example.Recruitment.Management.System.model.UserType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class UserRequestDto {

    private Long id;
    private String name;
    private String email;
    private String address;
    private UserType userType;
    private String passwordHash;
    private String profileHeadline;

}
