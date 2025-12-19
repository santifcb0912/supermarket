package com.santifcb0912.markertplace.supermarket.mapper;

import com.santifcb0912.markertplace.supermarket.dto.BranchDTO;
import com.santifcb0912.markertplace.supermarket.dto.ProductDTO;
import com.santifcb0912.markertplace.supermarket.dto.SaleDTO;
import com.santifcb0912.markertplace.supermarket.dto.SaleDetailDTO;
import com.santifcb0912.markertplace.supermarket.model.Branch;
import com.santifcb0912.markertplace.supermarket.model.Product;
import com.santifcb0912.markertplace.supermarket.model.Sale;

import java.math.BigDecimal;
import java.util.stream.Collectors;

public class Mapper {
    //===========Mapper from Product to ProductDTO============
    public static ProductDTO toDTO(Product p) {
        //controlo si en producto no hay nada retorne null
        if (p == null) return null;

        return ProductDTO.builder()
                .productId(p.getProductId())
                .productName(p.getProductName())
                .category(p.getCategory())
                .price(p.getPrice())
                .stockQuantity(p.getStockQuantity())
                .expirationDate(p.getExpirationDate())
                //ensamblo
                .build();
    }

    //==============Mapper from Sale to SaleDTO=================
    public static SaleDTO toDTO(Sale s) {
        //"   "
        if (s == null) return null;
        //detalle sea envocado a SailDetalDTO
        var detail = s.getSaleDetails().stream().map(detList ->//detlist es de tipo SaleDetail
                        SaleDetailDTO.builder()
                                //asigna a id de saledetailDTO el id de saleDetail
                                .saleDetailId(detList.getSaleDetailId())
                                .productId(detList.getProd().getProductId())
                                //asigna el nombre del producto de la lista de detalles de la venta
                                .prodName(detList.getProd().getProductName())
                                //asigna cant de productos
                                .cantProd(detList.getCantProd())
                                //asigna precio de la listade Detalles
                               .price(detList.getPrice())
                                /*multiplica y asigna al subtotal el precio que es de tipo bigdecimal y lo multiplica
                                por las unidades de ese tipo de producto de esa venta, pero al ser
                                cantProd de tipo integer, se hace un casteo a bigdecimal para que se pueda
                                multiplicar*/
                                .subTotal(detList.getPrice().multiply(
                                        //conversion de integer a bigdecimal
                                        BigDecimal.valueOf(detList.getCantProd())))
                                //ensambla
                                .build()
                //recolecta el stream y lo pasa a formato de lista SaleDetailDTO
        ).collect(Collectors.toList());

        //asigno la lista de detalles(factura) al total de la venta
        var total = detail.stream()
                .map(SaleDetailDTO::getSubTotal)
                //sumatoria de todos los subtotales
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return SaleDTO.builder()
                .saleId(s.getSaleId())
                .date(s.getSaleDate())
                .branchId(s.getBranch().getBranchId())
                .paymentMethod(s.getPaymentMethod())
                .discount(s.getDiscount())
                .state(s.getState())
                .details(detail)//(para salida)
                .detailList(null)//para entrada
                .totalAmount(s.getTotalAmount())
                .build();

    }

    //===========Mapper from Branch to BranchDTO=============
    public static BranchDTO toDTO(Branch bra) {
        //"   "
        if (bra == null) return null;
        return BranchDTO.builder()
                .branchId(bra.getBranchId())
                .name(bra.getName())
                .location(bra.getLocation())
                .manager(bra.getManager())
                .phoneNumber(bra.getPhoneNumber())
                .openingHours(bra.getOpeningHours())
                .build();


    }
}
