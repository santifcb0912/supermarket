package com.santifcb0912.markertplace.supermarket.repository;

import com.santifcb0912.markertplace.supermarket.model.SaleDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

 public interface ISaleDetailRepository extends JpaRepository<SaleDetail, Long> {

     /* metodo que permirte traer los detalles (todos los productos vendidos)de
      las ventas activas de una sucursal  concreta*/
     @Query("SELECT sd FROM SaleDetail sd " +
            "WHERE sd.sale.branch.branchId = :branchId "+
             "AND sd.sale.active = true")
    List<SaleDetail>findBySalesAndBranchId(@Param("branchId") Long branchId);
     //findBySaleBranchBranchIdAndSaleActiveTrue(Long branchId);
 }
