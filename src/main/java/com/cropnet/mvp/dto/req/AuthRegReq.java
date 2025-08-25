package com.cropnet.mvp.dto.req;

import lombok.Data;

@Data
public class AuthRegReq {
    private String name;
    private String email;
    private String password;
}
