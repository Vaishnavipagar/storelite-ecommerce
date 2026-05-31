package com.storelite.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.storelite.dto.LoginRequest;
import com.storelite.entity.User;
import com.storelite.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class UserController {

    @Autowired
    UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return service.register(user);
    }
    @PostMapping("/login")
    public String login(
        @RequestBody LoginRequest request) {

        return service.login(
            request.getEmail(),
            request.getPassword());
    }
}
