package edu.service;



import edu.model.entity.Category;
import edu.model.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Product save(Product product);
    void deleteById(Long id);
    List<Product> findByCategory(Category category);
    List<Product> findByCategoryId(Long categoryId);
    Product findByName(String name);
}
