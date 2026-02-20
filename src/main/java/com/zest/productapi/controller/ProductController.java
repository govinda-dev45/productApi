package com.zest.productapi.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zest.productapi.dto.*;
import com.zest.productapi.service.ProductService;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/v1/products (Pagination)
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProductResponse>>> getAll(
            Pageable pageable) {

        Page<ProductResponse> page = service.getAll(pageable);

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Products fetched successfully",
                        page));
    }

    // GET /api/v1/products/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Product fetched successfully",
                        service.getById(id)));
    }

    // POST /api/v1/products
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> create(
            @Valid @RequestBody ProductRequest request) {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Product created successfully",
                        service.create(request)));
    }

    // PUT /api/v1/products/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Product updated successfully",
                        service.update(id, request)));
    }

    // DELETE /api/v1/products/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Product deleted successfully",
                        null));
    }

    // GET /api/v1/products/{id}/items
    @GetMapping("/{id}/items")
    public ResponseEntity<ApiResponse<List<ItemResponse>>> getItems(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Items fetched successfully",
                        service.getItemsByProductId(id)));
    }
}
