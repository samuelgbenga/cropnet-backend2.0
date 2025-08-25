package com.cropnet.mvp.dto.resp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.cropnet.mvp.enums.OrderStatus;

import lombok.Data;

@Data
public class OrderDetailsResp {
    private Long id;
    private String product;
    private String buyer;
    private Integer quantity;
    private BigDecimal totalPrice;
    private OrderStatus status;
    private String deliveryAddress;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
