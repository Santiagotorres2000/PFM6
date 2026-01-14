package com.catalog_products.model.dto;

import java.util.List;
import java.util.Map;

import com.catalog_products.model.shared.Tag;

public class ProductResponse {

    private String id;
    private String name;
    private Double price;
    private String description;
    private Map<String, Object> especification;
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
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
   
}
