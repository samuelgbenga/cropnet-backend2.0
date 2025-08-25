package com.cropnet.mvp.dto.req;

import lombok.Data;

@Data
public class OrderReq {
    private Long productId;
    private Integer quantity;
    private String deliveryAddress;
}
