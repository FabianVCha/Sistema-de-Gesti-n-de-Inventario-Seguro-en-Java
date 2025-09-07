package com.inventory.adapters.persistence;

import com.inventory.domain.Product;

import com.inventory.domain.ProductRepository;


import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;


public class ProductRepositoryImpl implements ProductRepository{

    // Implementamos el almacenamiento por memoria

    private final ConcurrentHashMap<String, Product> storage = new ConcurrentHashMap<>();

        @Override
    public void save(Product product) {
        storage.put(product.getId(), product);
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Product> findAll() {
        return storage.values()
                      .stream()
                      .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(String id) {
        return storage.containsKey(id);
    }


}
