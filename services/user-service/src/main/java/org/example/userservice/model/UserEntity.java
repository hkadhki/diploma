package org.example.userservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Table(name = "users")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {


    @Id
    private UUID id;

    @Column(unique = true, nullable = false, length = 50)
    private String email;

    @Column()
    private String firstName;

    @Column
    private String lastName;
}
