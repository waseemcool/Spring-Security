package com.kss.learn.springsecurity.dto;

import com.kss.learn.springsecurity.enums.Role;
import lombok.Data;

@Data
public class RegisterUserRequest {

    private String username;
    private String password;
    private Role role;

}