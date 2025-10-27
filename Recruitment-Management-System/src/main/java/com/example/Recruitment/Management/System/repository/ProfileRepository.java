package com.example.Recruitment.Management.System.repository;


import com.example.Recruitment.Management.System.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
