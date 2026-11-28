
package com.example.menuservice.controller;

import com.example.menuservice.entity.ProductImage;
import com.example.menuservice.service.ProductImageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-images")
@CrossOrigin(origins = "*")
public class ProductImageController {

    private final ProductImageService productImageService;

    public ProductImageController(ProductImageService productImageService) {
        this.productImageService = productImageService;
    }

    // Lấy tất cả hình ảnh
    @GetMapping
    public ResponseEntity<List<ProductImage>> getAllProductImages() {
        return ResponseEntity.ok(productImageService.getAllProductImages());
    }

    // Lấy hình ảnh theo ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductImage> getProductImageById(@PathVariable Long id) {
        return productImageService.getProductImageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Thêm hình ảnh
    @PostMapping
    public ResponseEntity<ProductImage> createProductImage(
            @RequestBody ProductImage productImage) {
        return ResponseEntity.ok(
                productImageService.saveProductImage(productImage)
        );
    }

    // Cập nhật hình ảnh
    @PutMapping("/{id}")
    public ResponseEntity<ProductImage> updateProductImage(
            @PathVariable Long id,
            @RequestBody ProductImage productImage) {

        return productImageService.getProductImageById(id)
                .map(existingImage -> {
                    existingImage.setImageUrl(productImage.getImageUrl());
                    existingImage.setMenuItem(productImage.getMenuItem());

                    return ResponseEntity.ok(
                            productImageService.saveProductImage(existingImage)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Xóa hình ảnh
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductImage(@PathVariable Long id) {
        if (productImageService.getProductImageById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        productImageService.deleteProductImage(id);
        return ResponseEntity.noContent().build();
    }
}
