package com.example.Recruitment.Management.System.dto;

import com.example.Recruitment.Management.System.model.UserType;
import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String address;
    private UserType userType;
    private String passwordHash;
    private String profileHeadline;
}
