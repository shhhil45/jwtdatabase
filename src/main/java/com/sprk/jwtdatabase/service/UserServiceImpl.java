package com.sprk.jwtdatabase.service;

import com.sprk.jwtdatabase.dto.UserDto;
import com.sprk.jwtdatabase.entity.UserEntity;
import com.sprk.jwtdatabase.model.Roles;
import com.sprk.jwtdatabase.repository.UserRepository;
import com.sprk.jwtdatabase.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl {
    private final UserRepository repository;
    private final JwtUtil jwtUtil;

    @Autowired
    private final PasswordEncoder passwordEncoder;
    public UserEntity register(UserDto userDto) {
        UserEntity user=new UserEntity();
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setUsername(userDto.getUsername());
        user.setRole(userDto.getRole());
        repository.save(user);
//        if (userDto.getRole().equals("ADMIN")||userDto.getRole().equals("admin")||userDto.getRole().equals("Admin")){
//
//            user.setRole((Roles.ADMIN));
//        } else if (userDto.getRole().equals("USER")||userDto.getRole().equals("user")||userDto.getRole().equals("User")) {
//            user.setRole((Roles.USER));
//
//        }else {
//            throw new RuntimeException("Invalid User");
//        }
        return user;
    }

    public List<UserEntity> getallUser() {
        return repository.findAll();
    }

    public UserEntity login(String name, String password) {
        UserEntity user= repository.findByUsername(name).orElseThrow(()-> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(password,user.getPassword())){
            throw new RuntimeException("Invalid user");
        }
        return user;
    }

    public UserEntity showdetails(HttpServletRequest request, HttpServletResponse response) {
        String authHeader = request.getHeader("Authorization");

        String token = authHeader.substring(7);

        String username = jwtUtil.extractUserName(token);
        UserEntity user= repository.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found"));
        return user;
    }
}
