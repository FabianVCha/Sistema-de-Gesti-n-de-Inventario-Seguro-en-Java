package com.inventory.usecases;

import com.inventory.domain.Product;
import com.inventory.domain.ProductRepository;

import java.util.Optional;

/**
 * Caso de uso para actualizar un producto existente.
 * 
 * SRP: Esta clase se encarga únicamente de la lógica de actualización de productos.
 */
public class UpdateProductUseCase {

    private final ProductRepository repository;

    public UpdateProductUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public void execute(Product updatedProduct) {
        Optional<Product> existing = repository.findById(updatedProduct.getId());
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el producto con ID: " + updatedProduct.getId());
        }
        repository.save(updatedProduct);
    }
}
