package com.company.controller;

import com.company.dto.UserCreateDto;
import com.company.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody UserCreateDto dto) {

        ResponseEntity<?> response = userService.createUser(dto);

        if (response.getStatusCode().equals(HttpStatusCode.valueOf(400))) {
            return ResponseEntity.status(400).body(response);
        }

        if (response.getStatusCode().equals(HttpStatusCode.valueOf(403))) {
            return ResponseEntity.status(403).body(response);
        }

        if (response.getStatusCode().equals(HttpStatusCode.valueOf(404))) {
            return ResponseEntity.status(404).body(response);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/login")
    public ResponseEntity<?> login(@RequestParam String email, @RequestParam String password) {

        ResponseEntity<?> response = userService.getUser(email, password);

        return ResponseEntity.ok(response);
    }

}
