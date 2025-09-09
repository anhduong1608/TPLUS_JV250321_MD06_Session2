package edu.controller;


import edu.model.dto.response.ApiDataResponse;
import edu.model.entity.Product;
import edu.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Product>>> getAll() {
        ApiDataResponse<List<Product>> response = new ApiDataResponse<>(
                true,
                "Lấy danh sách sản phẩm thành công",
                productService.findAll(),
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Product>> getById(@PathVariable Long id) {
        return productService.findById(id)
                .map(product -> ResponseEntity.ok(
                        new ApiDataResponse<Product>(
                                true,
                                "lay thanh cong",
                                product,
                                HttpStatus.OK
                        )
                ))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiDataResponse<>(false,
                                "Không tìm thấy sản phẩm",
                                null,
                                HttpStatus.NOT_FOUND)
                ));
    }


    @PostMapping
//    public ResponseEntity<ApiDataResponse<Product>> create(@RequestBody Product product) {
//        Product saved = productService.save(product);
//        ApiDataResponse<Product> response = new ApiDataResponse<>(
//                true,
//                "Thêm sản phẩm thành công",
//                saved,
//                HttpStatus.CREATED
//        );
//        return ResponseEntity.status(HttpStatus.CREATED).body(response);
//    }
    public ResponseEntity<ApiDataResponse<Product>> save(@RequestBody Product product) {
        Product product1 = productService.save(product);
        ApiDataResponse<Product> response = new ApiDataResponse<>(
                true,
                "them thanh cong",
                product1,
                HttpStatus.OK
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    // PUT /products/{id}
    @PutMapping("/{id}")
//    public ResponseEntity<ApiDataResponse<Product>> update(@PathVariable Long id, @RequestBody Product product) {
//        return productService.findById(id)
//                .map(existing -> {
//                    existing.setName(product.getName());
//                    existing.setPrice(product.getPrice());
//                    existing.setCategory(product.getCategory());
//                    Product updated = productService.save(existing);
//                    return ResponseEntity.ok(
//                            new ApiDataResponse<>(true, "Cập nhật sản phẩm thành công", updated, HttpStatus.OK)
//                    );
//                })
//                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
//                        new ApiDataResponse<>(false, "Không tìm thấy sản phẩm", null, HttpStatus.NOT_FOUND)
//                ));
//    }

    public ResponseEntity<ApiDataResponse<Product>> update(@PathVariable Long id, @RequestBody Product product) {
        return productService.findById(id).map(
                product1 -> {
                    product1.setName(product.getName());
                    product1.setPrice(product.getPrice());
                    product1.setCategory(product.getCategory());
                    Product update = productService.save(product1);
                    ApiDataResponse<Product> response = new ApiDataResponse<>(
                            true,
                            "cap nhat thanh cong",
                            update,
                            HttpStatus.OK
                    );
                    return ResponseEntity.ok(response);
                }
        ).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiDataResponse<>(false,
                        "cap nhat khong thanh cong",
                        null,
                        HttpStatus.NOT_FOUND)

        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> delete(@PathVariable Long id) {
        productService.deleteById(id);
        ApiDataResponse<Void> response = new ApiDataResponse<>(
                true,
                "xoa thanh cong",
                null,
                HttpStatus.OK
        );
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }
    @GetMapping("/by-category")
    public ResponseEntity<ApiDataResponse<List<Product>>> getByCategory(@RequestParam Long categoryId) {
        List<Product> products =  productService.findByCategoryId(categoryId);
        ApiDataResponse<List<Product>> response = new ApiDataResponse<>(
                true,
                "lay danh sach theo id : "  + categoryId + "thanh cong",
                products,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
    @GetMapping("/search")
    public ResponseEntity<ApiDataResponse<Product>> getByName(@RequestParam String name) {
        Product product =  productService.findByName(name);
        ApiDataResponse<Product> response = new ApiDataResponse<>(
                true,
                "tim thanh cong",
                product,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
}
