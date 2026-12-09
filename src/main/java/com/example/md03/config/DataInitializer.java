package com.example.md03.config;

import com.example.md03.entity.ProductEntity;
import com.example.md03.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                ProductEntity p = new ProductEntity();
                p.setName("Áo thun basic");
                p.setSku("SKU-001");
                p.setImportPrice(new BigDecimal("80000"));
                p.setSellPrice(new BigDecimal("150000"));
                p.setStockQuantity(120);
                repository.save(p);
            }
        };
    }
}