package com.vamshi.authentication_management.client;

import com.vamshi.authentication_management.dto.UserManagementDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@FeignClient(
        name = "user-management",
        url = "${clients.user-management.url}"
)public interface UserManagementClient {

    @GetMapping("/user/fetch")  // ✅ add /user prefix if your controller has @RequestMapping("/user")
    ResponseEntity<Optional<UserManagementDto>> getUser(@RequestParam String userName,
                                                       @RequestParam String role);
}
