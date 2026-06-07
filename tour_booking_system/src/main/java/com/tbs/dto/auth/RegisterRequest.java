package com.tbs.dto.auth;

import com.tbs.enums.Role;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    private String fullName;

    private String email;

    private String mobile;

    private String password;
    
    private Role userRole;

}