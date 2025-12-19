package com.santifcb0912.markertplace.supermarket.service;

import com.santifcb0912.markertplace.supermarket.dto.ProductDTO;
import com.santifcb0912.markertplace.supermarket.exception.NotFoundException;
import com.santifcb0912.markertplace.supermarket.mapper.Mapper;
import com.santifcb0912.markertplace.supermarket.model.Product;
import com.santifcb0912.markertplace.supermarket.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService {

    private IProductRepository prodRepo;

    //Depedecy Injection By Constructor
    @Autowired
    public ProductService(IProductRepository prodRepo) {
        this.prodRepo = prodRepo;
    }


    //-------------------------ALTA--------------------------
    @Override
    public ProductDTO saveProduct(ProductDTO prodDto) {
        //paso el objeto dto a una entidad JPA de tipo product
        Product prod = Product.builder()
                .productName(prodDto.getProductName())
                .category(prodDto.getCategory())
                .expirationDate(prodDto.getExpirationDate())
                .price(prodDto.getPrice())
                .stockQuantity(prodDto.getStockQuantity())
                .build();
//convierto prod guardado a ProductDTO y lo retorno
        return Mapper.toDTO(prodRepo.save(prod));
    }

    //------------------------------LECTURA--------------------------
    @Override
    public List<ProductDTO> getProductList() {
        //List<Product> → Stream<Product> → Stream<ProductDTO> → List<ProductDTO>
        return prodRepo.findAll().stream().map(Mapper::toDTO).toList();
    }

    //--------------------------BAJA-----------------------
    @Override
    public void deleteProd(Long id) {
        //valido si existe o no para eliminar
        if (!prodRepo.existsById(id)) {
            throw new NotFoundException("No product found to delete");
        }
        prodRepo.deleteById(id);
    }

    //--------------------------MODIFICACION-------------------
    @Override
    public ProductDTO updateProduct(ProductDTO prodDto, Long id) {
        //busco si existe ese producto
        Product prod = prodRepo.findById(id).orElseThrow(() -> new NotFoundException("No product found"));
        //en caso de que si este seteo los nuevos valores
        prod.setProductName(prodDto.getProductName());
        prod.setCategory(prodDto.getCategory());
        prod.setStockQuantity(prodDto.getStockQuantity());
        prod.setExpirationDate(prodDto.getExpirationDate());
        prod.setPrice(prodDto.getPrice());
        //actualiza y retorna el producto
        Product updateProd = prodRepo.save(prod);
        return Mapper.toDTO(updateProd);
    }

}
