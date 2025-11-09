package com.vamshi.authentication_management.service;

import com.vamshi.authentication_management.client.UserManagementClient;
import com.vamshi.authentication_management.dto.TokenDto;
import com.vamshi.authentication_management.dto.UserManagementDto;
import com.vamshi.authentication_management.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationService {

    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final UserManagementClient userManagementClient;

    public TokenDto generateToken(String userName, String password, String role) {
        Optional<UserManagementDto> userManagementDto = userManagementClient.getUser(userName, role).getBody();
        UserManagementDto userManagementDto1 = userManagementDto.get();
        if (userName.equals(userManagementDto1.getUserName()) && passwordEncoder.matches(password, userManagementDto1.getPassword())) {
            return getTokenDto(userName, password, role);
        }
        return null;
    }

        private TokenDto getTokenDto (String userName, String password, String role){
            log.info("Generate token");
            String token = jwtUtil.getToken(userName, password, role);
            return new TokenDto(token);
        }
    }
