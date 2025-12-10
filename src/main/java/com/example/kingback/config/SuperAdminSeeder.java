package com.example.kingback.config;

import com.example.kingback.model.RoleEntity;
import com.example.kingback.model.User;
import com.example.kingback.repository.RoleRepository;
import com.example.kingback.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SuperAdminSeeder {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;

    @PostConstruct
    public void createSuperAdmin() {

        // Check if super admin ALREADY exists by email
        boolean exists = userRepo.findAll().stream()
                .anyMatch(u -> "superadmin@system.com".equals(u.getEmail()));

        if (!exists) {

            RoleEntity superRole = roleRepo.findByRoleName("SUPER_ADMIN")
                    .orElseThrow(() -> new RuntimeException("SUPER_ADMIN role not found"));

            User superAdmin = User.builder()
                    .fullName("Super Admin")
                    .email("superadmin@system.com")
                    .password("Admin@123") // plain password
                    .role(superRole)
                    .active(true)
                    .build();

            userRepo.save(superAdmin);

            System.out.println("✔ SUPER ADMIN CREATED: superadmin@system.com / Admin@123");
        }
    }
}
