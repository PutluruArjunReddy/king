package com.example.kingback.service;

import com.example.kingback.dto.LoginRequest;
import com.example.kingback.dto.LoginResponse;
import com.example.kingback.dto.UserResponseDTO;
import com.example.kingback.model.User;
import com.example.kingback.repository.UserRepository;
import com.example.kingback.config.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    // ============================================
    // LOGIN SERVICE
    // ============================================
    public LoginResponse login(LoginRequest request) {

        // 1. Find user by email
        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // 2. Validate password (plain text as per your requirement)
        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        // 3. Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail());

        // 4. Convert user → flat DTO
        UserResponseDTO userDTO = userService.convertToDTO(user);

        // 5. Create response
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setUser(userDTO);

        return response;
    }
}
