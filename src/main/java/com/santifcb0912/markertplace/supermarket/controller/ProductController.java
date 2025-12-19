package com.santifcb0912.markertplace.supermarket.controller;

import com.santifcb0912.markertplace.supermarket.dto.ProductDTO;
import com.santifcb0912.markertplace.supermarket.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final IProductService prodService;
    @Autowired
    public ProductController(IProductService prodService) {
        this.prodService = prodService;
    }

    //Alta
    @PostMapping
    public ResponseEntity<ProductDTO> saveProduct(@RequestBody ProductDTO prodDto) {
        ProductDTO create = prodService.saveProduct(prodDto);
        return ResponseEntity.created(URI.create("/api/products"
                + create.getProductId())).body(create);
    }

    //Lectura
    @GetMapping
    public ResponseEntity<List<ProductDTO>> productsList() {
        return ResponseEntity.ok(prodService.getProductList());
    }

    //Baja
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        prodService.deleteProd(id);
        return ResponseEntity.noContent().build();
    }

    //Modificacion
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@RequestBody ProductDTO prod, @PathVariable Long id) {

        return ResponseEntity.ok(prodService.updateProduct(prod, id));
    }
}
