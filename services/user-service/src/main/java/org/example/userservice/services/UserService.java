package org.example.userservice.services;

import org.example.userservice.dto.UserInfoDto;
import org.springframework.security.core.Authentication;

public interface UserService {
    UserInfoDto getUser(Authentication authentication);
}
