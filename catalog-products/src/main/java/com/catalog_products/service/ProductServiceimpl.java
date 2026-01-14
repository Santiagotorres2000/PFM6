package com.catalog_products.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.catalog_products.exception.ProductNotFoundException;
import com.catalog_products.exception.productIdNotFoundExcepcion;
import com.catalog_products.mapper.ProductMapper;
import com.catalog_products.model.document.Product;
import com.catalog_products.model.dto.ProductListResponse;
import com.catalog_products.model.dto.ProductRequest;
import com.catalog_products.model.dto.ProductResponse;
import com.catalog_products.model.shared.Tag;
import com.catalog_products.repository.ProductRepository;

@Service
public class ProductServiceimpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceimpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductResponse save(ProductRequest products) {
        var document = productMapper.toDocument(products);
        document = productRepository.save(document);
        var response = productMapper.toResponse(document);

        return response;
    }

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse getById(String id) {
        validateId(id);
        return productRepository.findById(id)
                .map(productMapper::toResponse)
                .orElseThrow(() -> new ProductNotFoundException());
    }

    @Override
    public ProductResponse updateProduct(String id, ProductRequest products) {
      validateId(id);

      Product product = productRepository.findById(id)
      .orElseThrow(() -> new ProductNotFoundException("Producto con el id" + id + "no encontrado"));

      product.setName(products.getName());
      product.setPrice(products.getPrice());
      product.setDescription(products.getDescription());
      product.setEspecification(products.getEspecification());
      product.setTags(products.getTags());

      Product update = productRepository.save(product);

      return productMapper.toResponse(update);
    }

    @Override
    public void delete(String id) {
        validateId(id);
        productRepository.deleteById(id);
    }

    @Override
    public ProductListResponse findByDescription(String textoBusqueda) {
        List<Product> productos = productRepository.findByNameOrDescriptionRegex(textoBusqueda);

        if (productos.isEmpty()) {
            throw new ProductNotFoundException("No existen productos que coincidan con la busqueda");
        }
        ProductListResponse response = new ProductListResponse();
        response.setProducts(productos.stream().map(productMapper::toResponse)
                .toList());
        return response;
    }

    @Override
    public ProductListResponse getByTags(Tag tag) {
        List<Product> productos = productRepository.findByTagsContaining(tag);

        if (productos.isEmpty()) {
            throw new ProductNotFoundException("No existen productos con la etiqueta solicitada");
        }
        ProductListResponse response = new ProductListResponse();
        response.setProducts(productos.stream().map(productMapper::toResponse)
                .toList());

        return response;

    }
     @Override
    public List<ProductResponse> findBySpecificationKeyValue(String key, String value) {
        validateSpecification(key, value);
        return productRepository.findBySpecificationKeyValue(key, value)
        .stream().map(productMapper::toResponse)
        .toList();
    }

    

    private void validateId(String id) {
        if (id == null || id.isBlank()) {

            throw new productIdNotFoundExcepcion("El id no puede ser nullo o estar vacion");

        }
    }

    private void validateSpecification(String key, String value){
        if(key == null || key.isBlank()){
            throw new IllegalArgumentException("La clave de especificacion es obligatoria");
        }
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El valor de la especificacion es obligatorio");
            
        }
    }

   
}
