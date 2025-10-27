package com.example.Recruitment.Management.System.controller;

import com.example.Recruitment.Management.System.dto.GenericResponseDto;
import com.example.Recruitment.Management.System.dto.JobRequestDto;
import com.example.Recruitment.Management.System.dto.JobResponseDto;
import com.example.Recruitment.Management.System.dto.UserResponseDto;
import com.example.Recruitment.Management.System.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping("/jobOpening")
    public ResponseEntity<GenericResponseDto<JobResponseDto>> jobOpening(@RequestBody JobRequestDto jobRequestDto, @RequestParam ){
        GenericResponseDto<JobResponseDto> responseDto = new GenericResponseDto<>();
        responseDto.setError(false);
        responseDto.setMessage("Current opening are : ");
        responseDto.setMeta(jobService.JobOpenings(jobRequestDto));
        return new ResponseEntity<>(responseDto,HttpStatus.CREATED);
    }
}
