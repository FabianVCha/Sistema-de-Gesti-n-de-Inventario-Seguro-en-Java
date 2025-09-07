package com.inventory.usecases;

import com.inventory.domain.ProductRepository;

/**
 * Caso de uso para eliminar un producto del inventario.
 * 
 * SRP: Esta clase se enfoca únicamente en la eliminación de productos.
 */
public class DeleteProductUseCase {

    private final ProductRepository repository;

    public DeleteProductUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public void execute(String productId) {
        if (!repository.existsById(productId)) {
            throw new IllegalArgumentException("No se puede eliminar. No existe un producto con ID: " + productId);
        }
        repository.deleteById(productId);
    }
}
