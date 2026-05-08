package com.duong.demo.repository;
import com.duong.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByNameContaining(String key);
    List<Product> findByPriceBetween(double min, double max);
    List<Product> findByCategory_CategoryId(int id);
    List<Product> findByCategory_NameContaining(String name);
    @Query("SELECT p FROM Product p WHERE p.price = (SELECT MAX(p2.price) FROM Product p2)")
    Product finfMostExpensiveProduct();
    @Query(value = "SELECT * FROM product order by product_id DESC LIMIT 3", nativeQuery = true)
    List<Product> findTop3Newest();

}
