package com.example.kingback.service;

import com.example.kingback.dto.CreateUserRequest;
import com.example.kingback.dto.UserResponseDTO;
import com.example.kingback.model.RoleEntity;
import com.example.kingback.model.User;
import com.example.kingback.repository.RoleRepository;
import com.example.kingback.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;

    // ===============================================
    // CREATE ADMIN (Requires SUPER_ADMIN roleId)
    // ===============================================
    public User createAdmin(String roleId, CreateUserRequest dto) {

        RoleEntity role = roleRepo.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Invalid roleId"));

        if (!role.getRoleName().equals("SUPER_ADMIN")) {
            throw new RuntimeException("Only SUPER_ADMIN can create ADMIN users");
        }

        RoleEntity adminRole = roleRepo.findByRoleName("ADMIN")
                .orElseThrow(() -> new RuntimeException("ADMIN role not found"));

        User admin = User.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .role(adminRole)
                .active(true)
                .build();

        return userRepo.save(admin);
    }

    // ===============================================
    // CREATE CLIENT USER (Requires ADMIN roleId)
    // ===============================================
    public User createClient(String roleId, CreateUserRequest dto) {

        RoleEntity adminRole = roleRepo.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Invalid ADMIN roleId"));

        if (!adminRole.getRoleName().equals("ADMIN")) {
            throw new RuntimeException("Only ADMIN can create CLIENT users");
        }

        RoleEntity clientRole = roleRepo.findByRoleName("CLIENT_USER")
                .orElseThrow(() -> new RuntimeException("CLIENT_USER role missing"));

        User client = User.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .role(clientRole)
                .active(true)
                .build();

        return userRepo.save(client);
    }

    // ===============================================
    // CONVERT ENTITY → DTO
    // ===============================================
    public UserResponseDTO convertToDTO(User user) {

        UserResponseDTO dto = new UserResponseDTO();

        dto.setUserId(user.getUserId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setActive(user.isActive());

        dto.setRoleId(user.getRole().getRoleId());
        dto.setRoleName(user.getRole().getRoleName());

        if (user.getParentUser() != null) {
            dto.setParentUserId(user.getParentUser().getUserId());
            dto.setParentUserName(user.getParentUser().getFullName());
        }

        return dto;
    }

    // ===============================================
    // GET ALL USERS
    // ===============================================
    public List<UserResponseDTO> getAllUsers() {
        List<User> users = userRepo.findAll();
        return users.stream()
                .map(this::convertToDTO)
                .toList();
    }
}
