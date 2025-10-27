package com.example.Recruitment.Management.System.controller;

import com.example.Recruitment.Management.System.dto.UserRequestDto;
import com.example.Recruitment.Management.System.model.User;
import com.example.Recruitment.Management.System.repository.UserRepository;
import com.example.Recruitment.Management.System.security.JwtTokenUtil;
import com.example.Recruitment.Management.System.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final JwtTokenUtil jwtTokenUtil;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    public AuthController(JwtTokenUtil jwtTokenUtil) {
        this.jwtTokenUtil = jwtTokenUtil;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody UserRequestDto request) {

        User user = userRepository.getUserByEmailAndPasswordHash(request.getEmail(), request.getPasswordHash()
        );
        if (user != null) {
            String token = jwtTokenUtil.generateToken(user.getEmail());
            return Map.of("token", token);
        } else {
            return Map.of("error", "Invalid credentials");
        }
    }
}
