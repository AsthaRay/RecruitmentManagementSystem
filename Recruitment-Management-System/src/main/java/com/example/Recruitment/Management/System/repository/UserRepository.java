package com.example.Recruitment.Management.System.repository;

import com.example.Recruitment.Management.System.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User getUserByEmailAndPasswordHash(String email, String passwordHash);
}
