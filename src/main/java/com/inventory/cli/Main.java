package com.inventory.cli;

import com.inventory.adapters.controller.ProductController;
import com.inventory.adapters.persistence.ProductRepositoryImpl;
import com.inventory.domain.ProductRepository;
import com.inventory.usecases.AddProductUseCase;
import com.inventory.usecases.UpdateProductUseCase;
import com.inventory.usecases.DeleteProductUseCase;
import com.inventory.usecases.ListAllProductsUseCase;

import java.math.BigDecimal;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        // Inyección de dependencias (composición manual)
        ProductRepository repository = new ProductRepositoryImpl();

        AddProductUseCase addProductUseCase = new AddProductUseCase(repository);
        UpdateProductUseCase updateProductUseCase = new UpdateProductUseCase(repository);
        DeleteProductUseCase deleteProductUseCase = new DeleteProductUseCase(repository);
        ListAllProductsUseCase listAllProductsUseCase = new ListAllProductsUseCase(repository);

        ProductController controller = new ProductController(
                addProductUseCase,
                updateProductUseCase,
                deleteProductUseCase,
                listAllProductsUseCase
        );

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Sistema de Inventario Seguro ===");

        while (running) {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Agregar producto");
            System.out.println("2. Actualizar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            String option = scanner.nextLine();

            try {
                switch (option) {
                    case "1":
                        System.out.print("ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Nombre: ");
                        String name = scanner.nextLine();
                        System.out.print("Precio: ");
                        BigDecimal price = new BigDecimal(scanner.nextLine());
                        System.out.print("Cantidad en stock: ");
                        int stock = Integer.parseInt(scanner.nextLine());

                        System.out.println(controller.addProduct(id, name, price, stock));
                        break;

                    case "2":
                        System.out.print("ID del producto a actualizar: ");
                        String updId = scanner.nextLine();
                        System.out.print("Nuevo nombre: ");
                        String updName = scanner.nextLine();
                        System.out.print("Nuevo precio: ");
                        BigDecimal updPrice = new BigDecimal(scanner.nextLine());
                        System.out.print("Nueva cantidad: ");
                        int updStock = Integer.parseInt(scanner.nextLine());

                        System.out.println(controller.updateProduct(updId, updName, updPrice, updStock));
                        break;

                    case "3":
                        System.out.print("ID del producto a eliminar: ");
                        String delId = scanner.nextLine();
                        System.out.println(controller.deleteProduct(delId));
                        break;

                    case "4":
                        System.out.println(controller.listAllProducts());
                        break;

                    case "5":
                        running = false;
                        System.out.println("👋 Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("❌ Opción inválida. Intente nuevamente.");
                }
            } catch (Exception e) {
                // Manejo seguro de errores
                System.out.println("⚠️ Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
