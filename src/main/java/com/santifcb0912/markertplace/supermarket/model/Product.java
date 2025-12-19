package com.santifcb0912.markertplace.supermarket.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.internal.build.AllowNonPortable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Entity
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE)
    private Long productId;
    private String productName;
    private LocalDate expirationDate;
    private BigDecimal price;
    private Long stockQuantity;
    private String category;

}
