package com.ecom.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateRequestDto {

    @NotBlank(message = "Name Req")
    private String name;
    @Email(message = "Valid Email Req")
    @NotBlank(message = "Email Req")
    private String email;
    @NotBlank(message = "password Req")
    @Size(min=6,message = "password must be at least 6 characters")
    private String password;

    private String phone;


}
