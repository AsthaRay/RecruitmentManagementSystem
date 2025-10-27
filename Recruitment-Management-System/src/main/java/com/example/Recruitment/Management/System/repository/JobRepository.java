package com.example.Recruitment.Management.System.repository;

import com.example.Recruitment.Management.System.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository  extends JpaRepository<Job, Long> {
}
