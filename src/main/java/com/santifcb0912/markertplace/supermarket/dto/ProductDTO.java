package com.santifcb0912.markertplace.supermarket.dto;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor @NoArgsConstructor
@Setter @Getter
@Builder
public class ProductDTO {
    private Long productId;
    private String productName;
    private LocalDate expirationDate;
    private BigDecimal price;
    private Long stockQuantity;
    private String category;

}
