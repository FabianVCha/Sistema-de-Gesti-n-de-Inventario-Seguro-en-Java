package com.inventory.usecases;

import com.inventory.domain.Product;
import com.inventory.domain.ProductRepository;

import java.util.List;

/**
 * Caso de uso para listar todos los productos del inventario.
 * 
 * SRP: Esta clase se encarga únicamente de recuperar la lista de productos.
 */
public class ListAllProductsUseCase {

    private final ProductRepository repository;

    public ListAllProductsUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> execute() {
        return repository.findAll();
    }
}
