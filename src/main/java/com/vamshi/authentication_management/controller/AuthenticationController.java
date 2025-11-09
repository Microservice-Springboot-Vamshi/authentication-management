package com.vamshi.authentication_management.controller;

import com.vamshi.authentication_management.dto.TokenDto;
import com.vamshi.authentication_management.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/token")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @GetMapping("/generatetoken")
    public ResponseEntity<TokenDto> generateToken(@RequestParam String userName,
                                                  @RequestParam String password,
                                                  @RequestParam String role){
        return new ResponseEntity<>(authenticationService.generateToken(userName,password,role), HttpStatus.OK);
    }
}
