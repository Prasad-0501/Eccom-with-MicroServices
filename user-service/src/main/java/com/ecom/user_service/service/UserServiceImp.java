package com.ecom.user_service.service;

import com.ecom.user_service.Exception.ResourceExists;
import com.ecom.user_service.Exception.ResourceNotFoundException;
import com.ecom.user_service.JwtUtil;
import com.ecom.user_service.dto.LoginRequestDto;
import com.ecom.user_service.dto.LoginResponseDto;
import com.ecom.user_service.dto.UserCreateRequestDto;
import com.ecom.user_service.dto.UserResponseDto;
import com.ecom.user_service.entity.User;
import com.ecom.user_service.mapper.AuthMapper;
import com.ecom.user_service.mapper.UserMapper;
import com.ecom.user_service.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImp  implements  UserService{
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthMapper authMapper;

    @Override
    public UserResponseDto register(UserCreateRequestDto dto) {

        if(userRepo.existsByEmail(dto.getEmail())){
            throw new ResourceExists("Email already exits");
        }

        User user = userMapper.toEntity(dto);
        User saved = userRepo.save(user);
        return userMapper.UserRespDto(saved);

    }

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {

      User user = userRepo.findByEmail(dto.getEmail())
              .orElseThrow(()-> new ResourceNotFoundException("Email doesnt exists"));


      Boolean ans=passwordEncoder.matches(dto.getPassword(),user.getPassword());

      if(!ans){
          throw  new ResourceNotFoundException("Invaild credentials");
       }
        String token = jwtUtil.generate_token(user.getId(),user.getEmail(),user.getRoles());

         return authMapper.toLoginResponse(user,token);

    }

    @Override
    public UserResponseDto getById(Long id) {
         User user=  userRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("User doesnt exists"));
    return userMapper.UserRespDto(user);
    }
}
