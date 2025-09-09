package edu.controller;


import edu.model.dto.response.ApiDataResponse;
import edu.model.entity.Category;
import edu.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Category>>> getAll() {
        ApiDataResponse<List<Category>> response = new ApiDataResponse<>(
                true,
                "Lấy danh sách thành công",
                categoryService.findAll(),
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Category>> getById(@PathVariable Long id) {
      Category category = categoryService.findById(id);
      if (category == null) {
          ApiDataResponse<Category> response = new ApiDataResponse<>(
                  false,
                  "không có đối tượng",
                  null,
                  HttpStatus.NOT_FOUND
          );
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
      }else  {
          ApiDataResponse<Category> response = new ApiDataResponse<>(
                  true,
                  "Lay thong tin thanh cong",
                  categoryService.findById(id),
                  HttpStatus.OK
          );
          return ResponseEntity.status(HttpStatus.OK).body(response);
      }
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Category>> create(@RequestBody Category category) {
        Category saved = categoryService.save(category);
        ApiDataResponse<Category> response = new ApiDataResponse<>(
                true,
                "Thêm mới thành công",
                saved,
                HttpStatus.CREATED
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Category>> update(@PathVariable Long id, @RequestBody Category category) {
        Category updated = categoryService.update(id, category);
        ApiDataResponse<Category> response = new ApiDataResponse<>(
                true,
                "Cập nhật thành công",
                updated,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> delete(@PathVariable Long id) {
        categoryService.delete(id);
        ApiDataResponse<Void> response = new ApiDataResponse<>(
                true,
                "Xóa thành công",
                null,
                HttpStatus.NO_CONTENT
        );
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }
}
