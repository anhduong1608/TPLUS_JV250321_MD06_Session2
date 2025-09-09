package edu.repo;

import edu.model.entity.Category;
import edu.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByCategory(Category category);

    List<Product> findByCategory_Id(Long categoryId);

    Product findByNameContainingIgnoreCase(String name);

    Product findByName(String name);
}
