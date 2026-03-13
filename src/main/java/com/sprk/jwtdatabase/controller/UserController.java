package com.sprk.jwtdatabase.controller;


import com.sprk.jwtdatabase.dto.UserDto;
import com.sprk.jwtdatabase.entity.UserEntity;
import com.sprk.jwtdatabase.service.UserServiceImpl;
import com.sprk.jwtdatabase.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor


public class UserController {
    private final UserServiceImpl service;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody UserDto userDto){
        UserEntity saved= service.register(userDto);
        return "user register successfully";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user")
    public List<UserEntity> getUser(){
        List<UserEntity> user=service.getallUser();
        return user;
    }
    @PostMapping("/login")
    public String login(@RequestBody String name,@RequestBody String password){
        UserEntity user=service.login(name,password);
        return jwtUtil.generateToken(user.getUsername(), String.valueOf(user.getRole()));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user/showdetails")
    public UserEntity getbyId(HttpServletRequest request, HttpServletResponse response){
        UserEntity user=service.showdetails(request,response);
        return user;
    }
}
