package com.santifcb0912.markertplace.supermarket.repository;

import com.santifcb0912.markertplace.supermarket.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IProductRepository extends JpaRepository<Product, Long> {
    //buscar producto por nombre
    //puede que devuelva o no un valor por eso Optional
    Optional<Product>findByProductName(String prodName);

    /*Despues de findBy he de poner el nombre del atributo de mi clase product
     para que jpa interprete que debe recibir un campo como argumento/parametro
     del tipo de mi atributo
     */
}
