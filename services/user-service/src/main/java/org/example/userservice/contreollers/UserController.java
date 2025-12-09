package org.example.userservice.contreollers;

import org.example.userservice.dto.UserInfoDto;
import org.example.userservice.services.UserService;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@EnableDiscoveryClient
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public UserInfoDto findById(Authentication authentication) {
        return userService.getUser(authentication);
    }
}
