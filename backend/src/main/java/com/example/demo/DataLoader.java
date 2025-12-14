// DataLoader.java
package com.example.demo;

import com.example.demo.entity.Product;
import com.example.demo.entity.Category; // adjust package if needed
import com.example.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // avoid duplicating data on every restart
        if(productRepository.count() == 0) {
            // If you have a Category entity and table, either fetch existing category or create a stub category.
            Category shirtsCategory = new Category();
            shirtsCategory.setCategoryId(1);           // only if your Category entity allows manual id
            shirtsCategory.setCategoryName("Shirts");

            Product p1 = new Product(
                "Men's Cotton Shirt",
                "Comfortable cotton shirt",
                new BigDecimal("799.00"),
                50,
                shirtsCategory,
                LocalDateTime.now(),
                LocalDateTime.now()
            );

            Product p2 = new Product(
                "Blue Denim Pants",
                "Stretch denim, slim fit",
                new BigDecimal("1199.00"),
                30,
                shirtsCategory, // change as needed
                LocalDateTime.now(),
                LocalDateTime.now()
            );

            productRepository.save(p1);
            productRepository.save(p2);
            System.out.println("Sample products inserted.");
        }
    }
}
