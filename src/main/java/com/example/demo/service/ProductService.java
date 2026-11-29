
package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.dto.ProductRequest;
import com.example.demo.repository.ProductRepository;
import com.example.demo.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // READ ALL
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // READ BY ID
    public Product getProductById(int id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id
                        )
                );
    }
    // CREATE
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // UPDATE
    public Optional<Product> updateProduct(
            int id, Product updatedProduct) {

        return productRepository.findById(id)
                .map(existingProduct -> {

                    existingProduct.setName(
                            updatedProduct.getName());

                    existingProduct.setPrice(
                            updatedProduct.getPrice());

                    return productRepository.save(existingProduct);
                });
    }

    // DELETE
    public boolean deleteProduct(int id) {

        if (!productRepository.existsById(id)) {
            return false;
        }

        productRepository.deleteById(id);
        return true;
    }
    
    public Product addProduct(ProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setPrice(request.getPrice());

        return productRepository.save(product);
    }
}
