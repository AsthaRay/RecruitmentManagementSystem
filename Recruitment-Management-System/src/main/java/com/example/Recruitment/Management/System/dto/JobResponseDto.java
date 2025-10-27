package com.example.Recruitment.Management.System.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class JobResponseDto {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime postedOn;
    private int totalApplications;
    private String companyName;

}
