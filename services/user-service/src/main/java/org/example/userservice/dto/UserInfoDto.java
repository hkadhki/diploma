package org.example.userservice.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.UUID;

@Data
public class UserInfoDto {
    private UUID id;
    private String email;
    private String firstName;
    private String lastName;
}
