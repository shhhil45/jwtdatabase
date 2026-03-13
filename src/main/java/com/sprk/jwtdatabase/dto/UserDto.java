package com.sprk.jwtdatabase.dto;

import com.sprk.jwtdatabase.model.Roles;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class UserDto {
    private String username;
    private String password;

    private Roles role;
}
