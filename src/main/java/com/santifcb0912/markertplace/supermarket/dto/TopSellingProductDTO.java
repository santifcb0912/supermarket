package com.santifcb0912.markertplace.supermarket.dto;

import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Builder
public class TopSellingProductDTO {

    //Info del producto
    private Long productId;
    private  String productName;
    private String category;

    //metricas de venta
    private Long totalQuantitySold;//cantidad total vendida
    private BigDecimal totalRevenue; //ingreso total generado
    private Long numberOfSales; //# de ventas en las que aparece

    //Info adicional
    private BigDecimal averageUnitPrice; //precio promedio de venta
}
