
package com.Ecommerce.Ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Ecommerce.Ecommerce.entity.Product;
import com.Ecommerce.Ecommerce.repository.ProductRepository;
import com.Ecommerce.Ecommerce.Exception.ResourceNotFoundException;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Add Product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Get Product By ID
    public Product getProductById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Product not found with ID: " + id));
    }

    // Update Product
    public Product updateProduct(Long id, Product newProduct) {

        Product oldProduct = getProductById(id);

        oldProduct.setName(newProduct.getName());
        oldProduct.setDescription(newProduct.getDescription());
        oldProduct.setPrice(newProduct.getPrice());
        oldProduct.setQuantity(newProduct.getQuantity());
        oldProduct.setCategory(newProduct.getCategory());

        return repository.save(oldProduct);
    }

    // Delete Product
    public void deleteProduct(Long id) {

        Product product = getProductById(id);

        repository.delete(product);
    }
}
