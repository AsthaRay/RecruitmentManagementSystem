package com.example.Recruitment.Management.System.controller;

import com.example.Recruitment.Management.System.dto.GenericResponseDto;
import com.example.Recruitment.Management.System.dto.UserRequestDto;
import com.example.Recruitment.Management.System.dto.UserResponseDto;
import com.example.Recruitment.Management.System.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping()
    public GenericResponseDto<UserResponseDto> signUp(@RequestBody UserRequestDto userDto) {
        GenericResponseDto<UserResponseDto> response = new GenericResponseDto<>();
        response.setError(false);
        response.setMessage("User signup successfully");
        response.setMeta(userService.signUp(userDto));
        return response;
    }
}
