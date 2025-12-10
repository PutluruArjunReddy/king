package com.example.kingback.dto;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String fullName;
    private String email;
    private String phone;
    private String password;


    private String roleId;
    private String roleName;

    private String parentUserId;
    private String parentUserName;

}
