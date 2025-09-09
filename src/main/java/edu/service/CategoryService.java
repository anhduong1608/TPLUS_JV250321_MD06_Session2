package edu.service;

import edu.model.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();

    Category save(Category category);

    Category update(Long id,Category category);

    Category findById(Long id);

    public void deleteById(Long id);

    void delete(Long id);
}
