package com.inventory.adapters.controller;

import com.inventory.domain.Product;
import com.inventory.usecases.AddProductUseCase;
import com.inventory.usecases.UpdateProductUseCase;
import com.inventory.usecases.DeleteProductUseCase;
import com.inventory.usecases.ListAllProductsUseCase;

import java.math.BigDecimal;
import java.util.List;

/**
 * Controlador que orquesta la interacción entre el "mundo externo"
 * y los casos de uso del dominio.
 *
 * SRP: Esta clase se centra únicamente en coordinar los casos de uso
 * y manejar excepciones de forma controlada.
 */
public class ProductController {

    private final AddProductUseCase addProductUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final DeleteProductUseCase deleteProductUseCase;
    private final ListAllProductsUseCase listAllProductsUseCase;

    public ProductController(
            AddProductUseCase addProductUseCase,
            UpdateProductUseCase updateProductUseCase,
            DeleteProductUseCase deleteProductUseCase,
            ListAllProductsUseCase listAllProductsUseCase
    ) {
        this.addProductUseCase = addProductUseCase;
        this.updateProductUseCase = updateProductUseCase;
        this.deleteProductUseCase = deleteProductUseCase;
        this.listAllProductsUseCase = listAllProductsUseCase;
    }

    public String addProduct(String id, String name, BigDecimal price, int stockQuantity) {
        try {
            Product product = new Product(id, name, price, stockQuantity);
            addProductUseCase.execute(product);
            return "✅ Producto agregado correctamente: " + product;
        } catch (Exception e) {
            return "❌ Error al agregar producto: " + e.getMessage();
        }
    }

    public String updateProduct(String id, String name, BigDecimal price, int stockQuantity) {
        try {
            Product product = new Product(id, name, price, stockQuantity);
            updateProductUseCase.execute(product);
            return "✅ Producto actualizado correctamente: " + product;
        } catch (Exception e) {
            return "❌ Error al actualizar producto: " + e.getMessage();
        }
    }

    public String deleteProduct(String id) {
        try {
            deleteProductUseCase.execute(id);
            return "✅ Producto eliminado correctamente con ID: " + id;
        } catch (Exception e) {
            return "❌ Error al eliminar producto: " + e.getMessage();
        }
    }

    public String listAllProducts() {
        try {
            List<Product> products = listAllProductsUseCase.execute();
            if (products.isEmpty()) {
                return "📦 No hay productos en el inventario.";
            }
            StringBuilder sb = new StringBuilder("📋 Lista de productos:\n");
            products.forEach(p -> sb.append("- ").append(p).append("\n"));
            return sb.toString();
        } catch (Exception e) {
            return "❌ Error al listar productos: " + e.getMessage();
        }
    }
}
