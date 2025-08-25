package com.cropnet.mvp.dto.resp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.cropnet.mvp.enums.OrderStatus;

import lombok.Data;

@Data
public class OrderResp {
        private Long id;
    private Long productId;
    private Long buyerId;
    private Integer quantity;
    private BigDecimal totalPrice;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
