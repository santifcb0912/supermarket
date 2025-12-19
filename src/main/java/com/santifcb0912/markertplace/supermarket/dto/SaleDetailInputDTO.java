package com.santifcb0912.markertplace.supermarket.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class SaleDetailInputDTO {
    private Long productId;
    private Integer cantProd;
    // Sin price, sin subTotal (se calculan en el backend)
}
