package com.catalog_products.exception;

public class ProductNotFoundException extends RuntimeException{

    public ProductNotFoundException(){
        this("El producto no fue encontrado");
    }

    public ProductNotFoundException(String message){
        super(message);
    }
    
}
