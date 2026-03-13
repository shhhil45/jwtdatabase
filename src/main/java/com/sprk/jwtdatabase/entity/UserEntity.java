package com.sprk.jwtdatabase.entity;

import com.sprk.jwtdatabase.model.Role;
import com.sprk.jwtdatabase.model.Roles;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;

    private String username;

    private String password;

    @Enumerated(EnumType.STRING)
    private Roles role;
}
