package edu.service.imp;

import edu.model.entity.Category;
import edu.repo.CategoryRepository;
import edu.service.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public Category update(Long id, Category category) {
        return categoryRepository.findById(id).map(
                c -> {
                    c.setName(category.getName());
                    c.setDescription(category.getDescription());
                    return categoryRepository.save(c);
                }
        ).orElseThrow(() -> new EntityNotFoundException("Category not found"));
    }

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("không tìm thấy đối tượng"));
    }

    @Override
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);

    }

    @Override
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
}
