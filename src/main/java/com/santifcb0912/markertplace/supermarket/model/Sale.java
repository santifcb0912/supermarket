package com.santifcb0912.markertplace.supermarket.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long saleId;
    @JsonFormat(pattern = "dd/MM/yy HH:mm:ss")
    private LocalDateTime saleDate;
    private String paymentMethod;
    private BigDecimal discount;
    private String state;

    @ManyToOne
    private Branch branch;//manySales ,one Branch

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true,
            fetch = FetchType.EAGER)
    private List<SaleDetail> saleDetails = new ArrayList<>();
    private BigDecimal totalAmount;

    //campo para borrado logico
    @Column(nullable = false)
    private Boolean active = true;//sale active,false= no active
}
