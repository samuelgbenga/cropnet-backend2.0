package com.cropnet.mvp.dto.resp;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductListResp {
      private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private String unit;
    private String seller;
}
