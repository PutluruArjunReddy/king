package com.example.kingback.config;

import com.example.kingback.model.RoleEntity;
import com.example.kingback.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleSeeder {

    private final RoleRepository roleRepo;

    @PostConstruct
    public void initRoles() {
        createRoleIfNotExists("SUPER_ADMIN", "Top level admin");
        createRoleIfNotExists("ADMIN", "Admin created by super admin");
        createRoleIfNotExists("CLIENT_USER", "Client user created by admin");
    }

    private void createRoleIfNotExists(String roleName, String description) {
        roleRepo.findByRoleName(roleName).orElseGet(() -> {
            RoleEntity role = RoleEntity.builder()
                    .roleName(roleName)
                    .description(description)
                    .build();
            return roleRepo.save(role);
        });
    }
}
