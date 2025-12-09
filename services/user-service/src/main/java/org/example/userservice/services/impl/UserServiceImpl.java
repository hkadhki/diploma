package org.example.userservice.services.impl;

import org.example.userservice.dto.UserInfoDto;
import org.example.userservice.exceptions.NotFoundUserException;
import org.example.userservice.mappers.UserMapper;
import org.example.userservice.model.UserEntity;
import org.example.userservice.repositories.UserRepository;
import org.example.userservice.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {
    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserInfoDto getUser(Authentication authentication) {
        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            Jwt jwt = jwtAuth.getToken();
            UUID uuid = UUID.fromString(jwt.getSubject());
            Optional<UserEntity> user = userRepository.findById(uuid);

            if (user.isPresent()) {
                return userMapper.toDto(user.get());
            }else {
                String email = jwt.getClaimAsString("email");
                String firstName = jwt.getClaimAsString("given_name");
                String lastName = jwt.getClaimAsString("family_name");

                UserEntity userEntity = new UserEntity(uuid, email, firstName, lastName);
                userRepository.save(userEntity);

                return userMapper.toDto(userEntity);
            }
        }

        throw new NotFoundUserException("User not found");
    }

}
