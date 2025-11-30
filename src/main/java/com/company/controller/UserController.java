package com.company.controller;

import com.company.dto.UserCreateDto;
import com.company.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserCreateDto user) {

        ResponseEntity<?> response = userService.createUser(user);

        return ResponseEntity.ok().body(response);
    }

    @GetMapping()
    public ResponseEntity<?> getUser(@RequestParam String email, @RequestParam String password) {

        ResponseEntity<?> response = userService.getUser(email, password);

        return ResponseEntity.ok().body(response);
    }
}
