package com.example.Recruitment.Management.System.service;

import com.example.Recruitment.Management.System.dto.UserRequestDto;
import com.example.Recruitment.Management.System.dto.UserResponseDto;
import com.example.Recruitment.Management.System.dtoFormatter.UserDtoFormatter;
import com.example.Recruitment.Management.System.model.User;
import com.example.Recruitment.Management.System.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserResponseDto signUp(UserRequestDto userRequestDto){
        User userEntity = UserDtoFormatter.toUserEntiy(userRequestDto);
        User savedUser = userRepository.save(userEntity);
        UserResponseDto userResponseDto = UserDtoFormatter.toUserResponseDto(savedUser);
        return userResponseDto;
    }




}
