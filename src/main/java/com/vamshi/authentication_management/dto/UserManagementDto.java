package com.vamshi.authentication_management.dto;

import lombok.Data;

@Data
public class UserManagementDto {
    private String userName;
    private String emailId;
    private Long phoneNumber;
    private Long userId;
    private String role;
    private String password;
}
