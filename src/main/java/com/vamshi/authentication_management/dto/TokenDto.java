package com.vamshi.authentication_management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenDto {
    private String access_token;
    private String refresh_token;
    private Boolean isAutherizationEnabled;
    public TokenDto(String access_token) {
        this.access_token = access_token;
    }
}
