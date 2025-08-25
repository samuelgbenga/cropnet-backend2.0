package com.cropnet.mvp.dto.resp;

import java.time.LocalDateTime;

import com.cropnet.mvp.enums.Role;

import lombok.Data;

@Data
public class UserResp {

    private Long id;
    private String name;
    private String email;
    private Role role;
    private String location;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
}
