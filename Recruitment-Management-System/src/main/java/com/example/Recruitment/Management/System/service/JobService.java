package com.example.Recruitment.Management.System.service;

import com.example.Recruitment.Management.System.dto.JobRequestDto;
import com.example.Recruitment.Management.System.dto.JobResponseDto;
import com.example.Recruitment.Management.System.dtoFormatter.JobDtoFormatter;
import com.example.Recruitment.Management.System.exceptions.UserTypeNotFound;
import com.example.Recruitment.Management.System.model.Job;
import com.example.Recruitment.Management.System.model.User;
import com.example.Recruitment.Management.System.model.UserType;
import com.example.Recruitment.Management.System.repository.JobRepository;
import com.example.Recruitment.Management.System.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private UserRepository userRepository;

    public JobResponseDto JobOpenings(JobRequestDto jobRequestDto, User loggedUser){
        if(loggedUser.getUserType() != UserType.ADMIN){
            throw new UserTypeNotFound();
        }
        Job job = JobDtoFormatter.toJobEntity(jobRequestDto);
        Job savedJob = jobRepository.save(job);
        JobResponseDto jobResponseDto = JobDtoFormatter.toJobResponseDto(savedJob);
        return jobResponseDto;
    }
}
