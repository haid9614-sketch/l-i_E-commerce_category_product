package com.duong.demo.repository;
import com.duong.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByNameContaining(String key);
    List<Product> findByPriceBetween(double min, double max);
    List<Product> findByCategory_CategoryId(int id);
    List<Product> findByCategory_NameContaining(String name);
}
