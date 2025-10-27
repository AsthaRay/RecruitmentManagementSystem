package com.example.Recruitment.Management.System.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String address;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    private String passwordHash;
    private String profileHeadline;
    @OneToOne(mappedBy = "applicant", cascade = CascadeType.ALL)
    private Profile profile;


}
