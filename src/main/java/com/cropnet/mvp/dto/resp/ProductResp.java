package com.cropnet.mvp.dto.resp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;


@Data
public class ProductResp {

    private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private String unit;
    private Long sellerId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
}
