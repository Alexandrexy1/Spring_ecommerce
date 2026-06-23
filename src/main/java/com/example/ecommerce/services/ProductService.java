package com.example.ecommerce.services;

import com.example.ecommerce.entities.Product;
import com.example.ecommerce.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(long id) {
        return repository.findById(id).get();
    }

    public void save(Product product) {
        repository.save(product);
    }

    public void update(Product newProduct, long id) {
        Product product = repository.findById(id).get();

        product.setName(newProduct.getName());
        product.setPrice(newProduct.getPrice());

        repository.save(product);
    }

    public void deleteById(long id) {
        repository.deleteById(id);
    }
}
