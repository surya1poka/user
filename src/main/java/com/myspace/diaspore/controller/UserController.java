package com.myspace.diaspore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.myspace.diaspore.dto.*;
import com.myspace.diaspore.model.User;
import com.myspace.diaspore.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE USER
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto create(@Valid @RequestBody RegisterUserRequest request) {

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User saved = userService.save(user);

        return new UserDto(
                saved.getId(),
                saved.getName(),
                saved.getEmail()
        );
    }

    // GET ALL USERS
    @GetMapping
    public List<UserDto> getAll() {
        return userService.findAll()
                .stream()
                .map(u -> new UserDto(u.getId(), u.getName(), u.getEmail()))
                .toList();
    }
}