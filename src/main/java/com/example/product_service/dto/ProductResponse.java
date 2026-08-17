package com.example.product_service.dto;

import lombok.*;

import java.math.BigDecimal;
@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponse {

   private Long id;
   private String skuCode;
   private String name;
   private String description;
   private BigDecimal price;

}
