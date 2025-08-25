package com.cropnet.mvp.dto.resp;

import lombok.Data;

@Data
public class AuthLoginResp {
    private String token;
    private Long expiresIn;
}
