package com.zest.productapi.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.zest.productapi.dto.ItemResponse;
import com.zest.productapi.dto.ProductRequest;
import com.zest.productapi.dto.ProductResponse;
import com.zest.productapi.entity.Product;
import com.zest.productapi.entity.Item;
import com.zest.productapi.repository.ProductRepository;
import com.zest.productapi.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    // ===============================
    // CREATE PRODUCT
    // ===============================
    @Override
    public ProductResponse create(ProductRequest request) {

        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setCreatedBy("admin");
        product.setCreatedOn(LocalDateTime.now());

        Product saved = repository.save(product);

        return mapToResponse(saved);
    }

    // ===============================
    // GET ALL PRODUCTS (Pagination)
    // ===============================
    @Override
    public Page<ProductResponse> getAll(Pageable pageable) {

        return repository.findAll(pageable)
                .map(this::mapToResponse);
    }

    // ===============================
    // GET PRODUCT BY ID
    // ===============================
    @Override
    public ProductResponse getById(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));

        return mapToResponse(product);
    }

    // ===============================
    // UPDATE PRODUCT
    // ===============================
    @Override
    public ProductResponse update(Long id, ProductRequest request) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));

        product.setProductName(request.getProductName());

        Product updated = repository.save(product);

        return mapToResponse(updated);
    }

    // ===============================
    // DELETE PRODUCT
    // ===============================
    @Override
    public void delete(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));

        repository.delete(product);
    }

    // ===============================
    // GET ITEMS BY PRODUCT ID
    // ===============================
    @Override
    public List<ItemResponse> getItemsByProductId(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));

        if (product.getItems() == null) {
            return null;
        }

        return product.getItems()
                .stream()
                .map(item -> new ItemResponse(
                        item.getId(),
                        item.getQuantity()))
                .collect(Collectors.toList());
    }

    // ===============================
    // PRIVATE MAPPER METHOD
    // ===============================
    private ProductResponse mapToResponse(Product product) {

        List<ItemResponse> itemResponses = null;

        if (product.getItems() != null) {
            itemResponses = product.getItems()
                    .stream()
                    .map(item -> new ItemResponse(
                            item.getId(),
                            item.getQuantity()))
                    .collect(Collectors.toList());
        }

        return new ProductResponse(
                product.getId(),
                product.getProductName(),
                product.getCreatedBy(),
                itemResponses);
    }
}
