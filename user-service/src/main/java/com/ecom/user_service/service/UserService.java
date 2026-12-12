package com.ecom.user_service.service;

import com.ecom.user_service.dto.LoginRequestDto;
import com.ecom.user_service.dto.LoginResponseDto;
import com.ecom.user_service.dto.UserCreateRequestDto;
import com.ecom.user_service.dto.UserResponseDto;

public interface UserService {
    UserResponseDto register(UserCreateRequestDto dto);
    LoginResponseDto login(LoginRequestDto dto);
    UserResponseDto getById(Long id);


}
