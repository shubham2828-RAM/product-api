package com.example.product_api.config;

import com.example.product_api.model.Product;
import com.example.product_api.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Add some sample products when application starts
        if (productRepository.count() == 0) {
            productRepository.save(new Product("iPhone 17", "Latest Apple smartphone", 85499.99));
            productRepository.save(new Product("Samsung Galaxy S25", "Android flagship phone", 130500.99));
            productRepository.save(new Product("MacBook Pro", "Apple laptop for professionals", 192900.99));
            productRepository.save(new Product("Dell Aspire", "Windows ultrabook", 99900.99));

            System.out.println("Sample data loaded successfully!");
        }
    }
}