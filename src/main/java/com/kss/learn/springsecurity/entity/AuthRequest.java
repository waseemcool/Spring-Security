package com.kss.learn.springsecurity.entity;

import lombok.Data;

@Data
public class AuthRequest {

    private String username;
    private String password;

}