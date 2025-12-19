package com.santifcb0912.markertplace.supermarket.controller;

import com.santifcb0912.markertplace.supermarket.dto.SaleDTO;
import com.santifcb0912.markertplace.supermarket.dto.TopSellingProductDTO;
import com.santifcb0912.markertplace.supermarket.exception.BadRequestException;
import com.santifcb0912.markertplace.supermarket.exception.ForbiddenException;
import com.santifcb0912.markertplace.supermarket.service.ISaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sales")//Define la ruta base del controller
public class SaleController {

    //==============dependecy injection by Setter=============

    private ISaleService saleServ;

    @Autowired
    public void setSaleServ(ISaleService saleServ) {
        this.saleServ = saleServ;
    }

    //=========================Alta==========================
    @PostMapping
    public ResponseEntity<SaleDTO> saveSaleDTO(@RequestBody SaleDTO saleDTO) {
        SaleDTO created = saleServ.saveSaleDTO(saleDTO);
        return ResponseEntity.created(URI.create("/api/sales"
                + created.getSaleId())).body(created);
    }

    //=======================Lectura===========================
    @GetMapping
    public ResponseEntity<List<SaleDTO>> getAllSales() {
        return ResponseEntity.ok(saleServ.getAllSales());
    }


    //========================Delete============================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id,
                                           @RequestParam(required = false)Boolean superUser){

      try{
          saleServ.deleteSale(id,superUser);
          return ResponseEntity.noContent().build();
      }catch (ForbiddenException exception){
          return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
      }
    }

    //=========================Modificacion====================
    @PutMapping("/{id}")
    public SaleDTO updateSale(@PathVariable Long id, @RequestBody SaleDTO saleDTO) {
        return saleServ.updateSale(id, saleDTO);

    }

    //======================Ventas por Sucursal================================
        @GetMapping("/by-branch/{branchId}")
        public ResponseEntity<List<SaleDTO>>getSalesByBranch(@PathVariable Long branchId){

        return ResponseEntity.ok(saleServ.getSalesByBranch(branchId));
        }

    //===================Ventas por sucursal en un rango de fechas===============
    @GetMapping("/by-branch/{branchId}/date-range")
    public ResponseEntity<List <SaleDTO>>getSalesByBranchAndDateRange(
            @PathVariable Long branchId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat (iso = DateTimeFormat.ISO.DATE) LocalDate endDate ){

        //delegar logica de negocio al service
        return  ResponseEntity.ok(saleServ.getSalesByBranchAndDateRange(branchId, startDate, endDate));

    }

    //============================Top Productos mas vendidos==============================

    @GetMapping("/top-Selling/{branchId}")
    public ResponseEntity<List<TopSellingProductDTO>>topSellingProductsDTO(
            @PathVariable Long branchId, @RequestParam Integer limit){

        //validar que limit sea positivo
        if (limit != null && limit <= 0) {
            throw new BadRequestException("Limit must be positive");
        }

        //delego al service
        List<TopSellingProductDTO> topProducts =
                saleServ.getTopSellingProducts(branchId,limit);

        return ResponseEntity.ok(topProducts);
    }

}
