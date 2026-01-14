package com.catalog_products.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.catalog_products.model.document.Product;
import com.catalog_products.model.shared.Tag;

public interface ProductRepository extends MongoRepository<Product, String> {

   @Query("""
{
  "$or": [
    { "name": { "$regex": ?0, "$options": "i" } },
    { "description": { "$regex": ?0, "$options": "i" } }
  ]
}
""")
List<Product> findByNameOrDescriptionRegex(String texto);

@Query("{ 'especification.?0': ?1 }")
List<Product> findBySpecificationKeyValue(String key, String value);



    // Optional<Product> findByDescription(String description);

    List<Product> findByTagsContaining(Tag tags);

}
