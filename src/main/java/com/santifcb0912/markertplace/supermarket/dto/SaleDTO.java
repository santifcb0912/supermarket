package com.santifcb0912.markertplace.supermarket.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SaleDTO {
    //dates of sale
    private Long saleId;
    @JsonFormat(pattern = "dd/MM/yy HH:mm:ss")
    private LocalDateTime date;
    private String paymentMethod;
    private BigDecimal discount;
    private String state;
    //dates of brancha
    private Long branchId;
    //para entrada (POST)
    private List<SaleDetailInputDTO>detailList;
    //para salida (GET)
    private List<SaleDetailDTO> details;//con precio y subtotal
    private BigDecimal totalAmount;
}
