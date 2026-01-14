package com.catalog_products.model.dto;

import java.util.List;
import java.util.Map;

import com.catalog_products.model.shared.Tag;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ProductRequest {
    @NotBlank(message = "El nombre del producto es obligatorio")
    private String name;
    @NotNull(message = "El precio del producto es obligatorio ")
    @Positive(message = "El precio del producto no puede ser negativo")
    private Double price;
    @NotBlank(message = "El producto debe tener una descripcion")
    private String description;
    private Map<String, Object> especification;
    @NotEmpty(message = "La lista de tags no puede estar vacia")
    private List<Tag> tags;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, Object> getEspecification() {
        return especification;
    }

    public void setEspecification(Map<String, Object> especification) {
        this.especification = especification;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

}
