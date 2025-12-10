package com.example.kingback.controller;

import com.example.kingback.dto.CreateUserRequest;

import com.example.kingback.dto.UserResponseDTO;
import com.example.kingback.model.User;
import com.example.kingback.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // =========================================
    // CREATE ADMIN API (Requires SUPER_ADMIN roleId)
    // =========================================
    @PostMapping("/create-admin/{roleId}")
    public ResponseEntity<User> createAdmin(
            @PathVariable String roleId,
            @RequestBody CreateUserRequest dto
    ) {
        return ResponseEntity.ok(userService.createAdmin(roleId, dto));
    }


    @PostMapping("/create-client/{roleId}")
    public ResponseEntity<User> createClient(
            @PathVariable String roleId,
            @RequestBody CreateUserRequest dto
    ) {
        return ResponseEntity.ok(userService.createClient(roleId, dto));
    }


    @GetMapping("/all")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }


}
