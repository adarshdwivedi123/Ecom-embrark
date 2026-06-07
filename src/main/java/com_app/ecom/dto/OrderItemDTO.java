package com_app.ecom.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderItemDTO {
    private Long id;
    private Long  prodductId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subTotal;


//    public OrderItemDTO(Long id, Long id1, Integer quanity, BigDecimal multiply) {
//    }
}
