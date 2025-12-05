package com.example.demo.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UpdateRequestDTO;
import com.example.demo.entity.User;
import com.example.demo.services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) { 
        this.userService = userService;
    }

    @GetMapping
    public String getUsers() {
        return "User endpoint is working! Hurrah Ashutosh.";
    }
    @PostMapping("/createUser")
    public ResponseEntity<User> createUser(@RequestBody(required = true) User user) {
        User savedUser = userService.createUser(user);
        return ResponseEntity.ok(savedUser);
    }
    
    @PutMapping("/updateUser")
    public ResponseEntity<User> updateUser(@RequestBody(required = true) UpdateRequestDTO request) {
        User updateUser = userService.updateUser(request);
        return ResponseEntity.ok(updateUser);
    }

    @GetMapping("/details")
    public List<User> getAllUserDetails() {
        return userService.getAllUser();
    }
}