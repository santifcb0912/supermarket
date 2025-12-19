package com.santifcb0912.markertplace.supermarket.service;

import com.santifcb0912.markertplace.supermarket.dto.SaleDTO;
import com.santifcb0912.markertplace.supermarket.dto.TopSellingProductDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface ISaleService {
    //Alta
    SaleDTO saveSaleDTO(SaleDTO saleDto);

    //Lectura solo ventas activas
    List<SaleDTO> getAllSales();

    //Baja
    void deleteSale(Long id,boolean isSuperUser);

    //Edicion
    SaleDTO updateSale(Long id, SaleDTO saleDTO);

    // GetSales by Branch
    public List <SaleDTO>getSalesByBranch(Long branchId);

    //GetSales by Branch and specific Dates
    List <SaleDTO> getSalesByBranchAndDateRange(Long branchId, LocalDate startDate, LocalDate endDate);

    //Obtener lista de productos mas vendidos de manera activa x sucursal
    //Los retorna de manera descendente
    List<TopSellingProductDTO> getTopSellingProducts(Long branchId, Integer limit);

}
