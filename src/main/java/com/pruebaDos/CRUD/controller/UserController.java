package com.pruebaDos.CRUD.controller;

import com.pruebaDos.CRUD.dto.*;
import com.pruebaDos.CRUD.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 🟢 CREATE
    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDTO> registerUser(@RequestBody UserRegisterRequestDTO user) {
        UserRegisterResponseDTO response = userService.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 🟢 LOGIN
    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDTO> login(@RequestBody UserLoginRequestDTO user) {
        UserLoginResponseDTO response = userService.login(user);
        return ResponseEntity.ok(response);
    }

    // 🟢 READ (PROFILE)
    @GetMapping("/{id}")
    public ResponseEntity<UserProfileResponseDTO> getUserProfile(@PathVariable Long id) {
        UserProfileResponseDTO response = userService.getProfile(id);
        return ResponseEntity.ok(response);
    }

    // 🟢 UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<UserUpdateResponseDTO> updateUser(@PathVariable Long id, @RequestBody UserUpdateRequestDTO user) {
        user.setId(id); // aseguramos que el ID venga del path
        UserUpdateResponseDTO response = userService.update(user);
        return ResponseEntity.ok(response);
    }

    // 🟢 DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<UserDeleteResponseDTO> deleteUser(@PathVariable Long id) {
        UserDeleteResponseDTO response = userService.delete(id);
        return ResponseEntity.ok(response);
    }
}

