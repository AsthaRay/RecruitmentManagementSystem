package com.example.Recruitment.Management.System.dtoFormatter;

import com.example.Recruitment.Management.System.dto.UserRequestDto;
import com.example.Recruitment.Management.System.dto.UserResponseDto;
import com.example.Recruitment.Management.System.model.User;


public class UserDtoFormatter {

    public static UserRequestDto userDto(User user){
        UserRequestDto userRequestDto = new UserRequestDto();
        userRequestDto.setId(user.getId());
        userRequestDto.setName(user.getName());
        userRequestDto.setEmail(user.getEmail());
        userRequestDto.setAddress(user.getAddress());
        userRequestDto.setUserType(user.getUserType());
        userRequestDto.setPasswordHash(user.getPasswordHash());
        userRequestDto.setProfileHeadline(user.getProfileHeadline());
        return userRequestDto;
    }
    public static UserResponseDto toUserResponseDto(User userEntity) {
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setId(userEntity.getId());
        userResponseDto.setName(userEntity.getName());
        userResponseDto.setEmail(userEntity.getEmail());
        userResponseDto.setAddress(userEntity.getAddress());
        userResponseDto.setUserType(userEntity.getUserType());
        userResponseDto.setPasswordHash(userEntity.getPasswordHash());
        userResponseDto.setProfileHeadline(userEntity.getProfileHeadline());
        return userResponseDto;
    }

    public static User toUserEntiy(UserRequestDto userRequestDto){
        User userEntity = new User();
        userEntity.setId(userRequestDto.getId());
        userEntity.setName(userRequestDto.getName());
        userEntity.setEmail(userRequestDto.getEmail());
        userEntity.setAddress(userRequestDto.getAddress());
        userEntity.setUserType(userRequestDto.getUserType());
        userEntity.setPasswordHash(userRequestDto.getPasswordHash());
        userEntity.setProfileHeadline(userRequestDto.getProfileHeadline());
        return userEntity;
    }
}
