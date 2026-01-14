package com.catalog_products.service;

import java.util.List;

import com.catalog_products.model.dto.ProductListResponse;
import com.catalog_products.model.dto.ProductRequest;
import com.catalog_products.model.dto.ProductResponse;
import com.catalog_products.model.shared.Tag;

public interface ProductService {

    ProductResponse save(ProductRequest products);

    List<ProductResponse> getAll();

    ProductResponse getById(String id);

    void delete(String id);

    ProductListResponse findByDescription(String textoBusqueda);

    ProductListResponse getByTags(Tag tags);

    ProductResponse updateProduct(String id, ProductRequest products);

    List<ProductResponse> findBySpecificationKeyValue(String key, String value);



}
