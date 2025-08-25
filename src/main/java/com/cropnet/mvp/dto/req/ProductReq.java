package com.cropnet.mvp.dto.req;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductReq {

    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private String unit;
    private String category;
    
}
