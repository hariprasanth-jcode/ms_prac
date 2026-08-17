package com.example.product_service.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class ProductRequest {

    private String skuCode;
    private String name;
    private String description;
    private BigDecimal price;

}
