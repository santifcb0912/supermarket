package com.santifcb0912.markertplace.supermarket.dto;

import lombok.*;

import java.math.BigDecimal;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class SaleDetailDTO {
    private Long saleDetailId;
    private Long productId;
    private String prodName;
    private Integer cantProd;
    private BigDecimal price;
    private BigDecimal subTotal;

}
