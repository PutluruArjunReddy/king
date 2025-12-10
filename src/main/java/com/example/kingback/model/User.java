package com.example.kingback.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "user_id", updatable = false, nullable = false)
    private String userId;

    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;  // ← PLAIN TEXT (as you requested)

    private String phone;

    private boolean active = true;

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleEntity role;     // Relationship to RoleEntity

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private User parentUser;     // Self join (user under another user)
}
