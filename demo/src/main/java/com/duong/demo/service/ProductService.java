package com.duong.demo.service;

import com.duong.demo.entity.Product;
import com.duong.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }
    public Product findByID(int id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("khong tim thay san pham"));

    }
    public void deleteById(int id) {
        productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("khong tim thay san pham can xoa"));
        productRepository.deleteById(id);
    }
    public List<Product> search(String name) {
        return productRepository.findByNameContaining(name);
    }
    public List<Product> filterByPrice(double min, double max) {
        return productRepository.findByPriceBetween(min, max);
    }
    public List<Product> filterByCategoryId(int id) {
        return productRepository.findByCategory_CategoryId(id);
    }
    public List<Product> filterByCategoryName(String name) {
        return productRepository.findByCategory_NameContaining(name);
    }
    public Product findMostExpensive() {
        return productRepository.finfMostExpensiveProduct();
    }
    public List<Product> findTop3Newest() {
        return productRepository.findTop3Newest();
    }
}
