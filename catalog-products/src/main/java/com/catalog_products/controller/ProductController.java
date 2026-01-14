package com.catalog_products.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.catalog_products.model.dto.ProductListResponse;
import com.catalog_products.model.dto.ProductRequest;
import com.catalog_products.model.dto.ProductResponse;
import com.catalog_products.model.shared.Tag;
import com.catalog_products.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return productService.getAll();
    }

    @PostMapping
    public ProductResponse createNewProduct(@RequestBody @Valid ProductRequest products) {
        return productService.save(products);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable String id) {
        return productService.getById(id);
    }

    @PutMapping("/{id}")
    public ProductResponse upgradeProduct(@PathVariable String id, @RequestBody @Valid ProductRequest products) {
        return productService.updateProduct(id, products);
    }

    @DeleteMapping("/{id}")
    public void deleteProducts(@PathVariable String id) {
        productService.delete(id);
    }

    @GetMapping("/find")
    public ProductListResponse findProductByParams(@RequestParam ("b") String textoBusqueda){
        return productService.findByDescription(textoBusqueda);
    }

    @GetMapping("/tag")
    public ProductListResponse findProductByTag(@RequestParam ("b") Tag tag){
    return productService.getByTags(tag);
    }

    @GetMapping("/especifation")
    public List<ProductResponse> findProductsKeyValue(@RequestParam ("k")String key,@RequestParam("v") String value){
        return productService.findBySpecificationKeyValue(key, value);
    }

  
}
