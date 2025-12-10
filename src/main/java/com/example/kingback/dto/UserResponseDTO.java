package com.example.kingback.dto;

import lombok.Data;

@Data
public class UserResponseDTO {

    private String userId;
    private String fullName;
    private String email;
    private String phone;
    private boolean active;

    private String roleId;
    private String roleName;

    private String parentUserId;
    private String parentUserName;
}
