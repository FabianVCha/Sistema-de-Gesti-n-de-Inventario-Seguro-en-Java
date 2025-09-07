package com.inventory.usecases;

import com.inventory.domain.Product;
import com.inventory.domain.ProductRepository;

/**
 * Caso de uso para agregar un nuevo producto al inventario.
 * 
 * SRP: Esta clase se enfoca únicamente en la operación de agregar productos.
 */
public class AddProductUseCase {

    private final ProductRepository repository;

    public AddProductUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public void execute(Product product) {
        if (repository.existsById(product.getId())) {
            throw new IllegalArgumentException("Ya existe un producto con el ID: " + product.getId());
        }
        repository.save(product);
    }
}
