
package com.example.menuservice.service;

import com.example.menuservice.entity.ProductImage;
import com.example.menuservice.repository.ProductImageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductImageService {

    private final ProductImageRepository productImageRepository;

    public ProductImageService(ProductImageRepository productImageRepository) {
        this.productImageRepository = productImageRepository;
    }

    // Lấy tất cả hình ảnh
    public List<ProductImage> getAllProductImages() {
        return productImageRepository.findAll();
    }

    // Lấy hình ảnh theo ID
    public Optional<ProductImage> getProductImageById(Long id) {
        return productImageRepository.findById(id);
    }

    // Thêm hoặc cập nhật hình ảnh
    public ProductImage saveProductImage(ProductImage productImage) {
        return productImageRepository.save(productImage);
    }

    // Xóa hình ảnh theo ID
    public void deleteProductImage(Long id) {
        productImageRepository.deleteById(id);
    }
}
