package com.tbs.dto.auth;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
// LoginResponse
public class AuthResponse {

    private String token;

    private String role;

    private String message;
}
