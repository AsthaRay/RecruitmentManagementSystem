package com.example.Recruitment.Management.System.controllerAdvice;


import com.example.Recruitment.Management.System.dto.GenericResponseDto;
import com.example.Recruitment.Management.System.exceptions.UserTypeNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserTypeNotFound.class)
    public ResponseEntity<GenericResponseDto<Object>> handleRoleNotFoundException(){
        GenericResponseDto<Object> genericResponse = new GenericResponseDto<>();
        genericResponse.setError(true);
        genericResponse.setMessage("Only Admin can access it");
        return new ResponseEntity<>(genericResponse, HttpStatus.NOT_FOUND);
    }
}
