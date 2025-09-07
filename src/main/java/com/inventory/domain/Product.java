package com.inventory.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Product{

    private final String id;
    private String name;
    private BigDecimal price;
    private int StockQuantity;


    // Generamos el constructor

    public Product(String id, String name, BigDecimal price, int StockQuantity)
    {

      // Validaciones
      if(id == null || id.isBlank()){
        throw new IllegalArgumentException("El id del producto no puede ser nulo o estar vacio");
      }

      if(name == null || name.isBlank()){
        throw new IllegalArgumentException("El Nombre del producto no puede ser nulo o estar vacio");
      }

      if(price == null || price.compareTo(BigDecimal.ZERO)<0){
        throw new IllegalArgumentException("El precio del producto no puede ser nulo ni ser negativo");
      }

      if(StockQuantity < 0){
        throw new IllegalArgumentException("El Stock no puede ser negativo");
      }

      this.id = id;
      this.name = name;
      this.price = price;
      this.StockQuantity = StockQuantity;
        
    }

    //Getters

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public BigDecimal getPrice(){
        return price;
    }

    public int getStockQuantity(){
        return StockQuantity;
    }

    //Setter con las validaciones tempranas
    public void setName(String name){

      if(name == null || name.isBlank()){
        throw new IllegalArgumentException("El Nombre del producto no puede ser nulo o estar vacio");
      }
      this.name = name;
    }

    public void SetPrice(BigDecimal price){
    
      if(price == null || price.compareTo(BigDecimal.ZERO)<0){
        throw new IllegalArgumentException("El precio del producto no puede ser nulo ni ser negativo");
      }
      this.price = price;
    }

    public void SetStoclQuantity(int StockQuantity){

      if(StockQuantity < 0){
        throw new IllegalArgumentException("El Stock no puede ser negativo");
      }

      this.StockQuantity = StockQuantity;
    }
    

    @Override
    public String toString(){
        return String.format("Product{id='%s', name='%s', price='%s', StockQuantity='%s'", id, name, price, StockQuantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return id.equals(product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}