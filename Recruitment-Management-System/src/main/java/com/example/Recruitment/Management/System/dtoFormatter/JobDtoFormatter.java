package com.example.Recruitment.Management.System.dtoFormatter;


import com.example.Recruitment.Management.System.dto.JobRequestDto;
import com.example.Recruitment.Management.System.dto.JobResponseDto;
import com.example.Recruitment.Management.System.model.Job;

public class JobDtoFormatter {

    public static JobRequestDto toJobDto(Job job){
        JobRequestDto jobRequestDto = new JobRequestDto();
        jobRequestDto.setId(job.getId());
        jobRequestDto.setTitle(job.getTitle());
        jobRequestDto.setDescription(job.getDescription());
        jobRequestDto.setCompanyName(job.getCompanyName());
        jobRequestDto.setPostedOn(job.getPostedOn());
        jobRequestDto.setTotalApplications(job.getTotalApplications());
        return jobRequestDto;
    }

    public static JobResponseDto toJobResponseDto(Job job){
        JobResponseDto jobResponseDto = new JobResponseDto();
        jobResponseDto.setId(job.getId());
        jobResponseDto.setTitle(job.getTitle());
        jobResponseDto.setDescription(job.getDescription());
        jobResponseDto.setCompanyName(job.getCompanyName());
        jobResponseDto.setPostedOn(job.getPostedOn());
        jobResponseDto.setTotalApplications(job.getTotalApplications());
        return jobResponseDto;
    }

    public static Job toJobEntity(JobRequestDto jobRequestDto){
        Job job = new Job();
        job.setId(jobRequestDto.getId());
        job.setTitle(jobRequestDto.getTitle());
        job.setDescription(jobRequestDto.getDescription());
        job.setCompanyName(jobRequestDto.getCompanyName());
        job.setPostedOn(jobRequestDto.getPostedOn());
        job.setTotalApplications(jobRequestDto.getTotalApplications());
        return job;
    }
}
