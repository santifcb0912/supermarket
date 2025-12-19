package com.santifcb0912.markertplace.supermarket.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter
@Entity
public class SaleDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long saleDetailId;

    //Sale
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_sale")
    private Sale sale;//Many Details in one Sale

    //Product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_Products")
    private Product prod;
    private Integer cantProd;
    private BigDecimal price;
}
