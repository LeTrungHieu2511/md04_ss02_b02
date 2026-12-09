package com.example.md03.service;

import com.example.md03.dto.ProductResponseDTO;
import com.example.md03.entity.ProductEntity;
import com.example.md03.exception.ResourceNotFoundException;
import com.example.md03.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponseDTO getProductById(Long id) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm id = " + id));
        return toDto(entity);
    }

    private ProductResponseDTO toDto(ProductEntity entity) {
        return new ProductResponseDTO(entity.getId(), entity.getName(), entity.getSellPrice());
    }
}