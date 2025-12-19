package com.santifcb0912.markertplace.supermarket.service;

import com.santifcb0912.markertplace.supermarket.dto.ProductDTO;
import com.santifcb0912.markertplace.supermarket.model.Product;

import java.util.List;

public interface IProductService {
    //Alta
    ProductDTO saveProduct(ProductDTO prodDto);
   //Lectura
    List<ProductDTO> getProductList();
    //Baja
    void deleteProd(Long id);
   //modificacion
    ProductDTO updateProduct(ProductDTO prodDto,Long id);

}
