package com.catalog_products.mapper;

import org.springframework.stereotype.Component;

import com.catalog_products.model.document.Product;
import com.catalog_products.model.dto.ProductRequest;
import com.catalog_products.model.dto.ProductResponse;

@Component
public class ProductMapper {

    public Product toDocument(ProductRequest info) {
        var response = new Product();
        response.setName(info.getName());
        response.setPrice(info.getPrice());
        response.setDescription(info.getDescription());
        response.setEspecification(info.getEspecification());
        response.setTags(info.getTags());

        return response;

    }   

    public ProductResponse toResponse(Product info) {
        var response = new ProductResponse();

        response.setId(info.getId());
        response.setName(info.getName());
        response.setPrice(info.getPrice());
        response.setDescription(info.getDescription());
        response.setEspecification(info.getEspecification());
        response.setTags(info.getTags());

        return response;

    }
}
