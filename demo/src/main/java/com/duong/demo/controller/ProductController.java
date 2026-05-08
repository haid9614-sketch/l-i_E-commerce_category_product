package com.duong.demo.controller;
import com.duong.demo.entity.Product;
import com.duong.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    ProductService productService;
    // http://localhost:8080/api/products
    @GetMapping
    public List<Product> getAll() {
        return productService.findAll();
    }
    @PostMapping
    public String addProduct(@RequestBody Product product) {
        productService.addProduct(product);
        return "da them san pham thanh cong";
    }
    // http://localhost:8080/api/products/1
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable("id") int id) {
        productService.deleteById(id);
    }
    // http://localhost:8080/api/products/1
    @GetMapping("/{id}")
    public Product findById(@PathVariable("id") int id) {
        return productService.findByID(id);
    }
    // http://localhost:8080/api/products/search?key=iphone
    @GetMapping("/search")
    public List<Product> search(@RequestParam(name = "key") String key) {
        return productService.search(key);
    }
    // http://localhost:8080/api/products/filter?min=20000000&max=30000000
    @GetMapping("/filter")
    public List<Product> filterByPrice(@RequestParam(name = "min") double min,
                                       @RequestParam(name = "max") double max) {
        return productService.filterByPrice(min, max);
    }
    // http://localhost:8080/api/products/category/1
    @GetMapping("/category/{id}")
    public List<Product> filterByCategoryId(@PathVariable("id") int id) {
        return productService.filterByCategoryId(id);
    }
    // http://localhost:8080/api/products/category/name?name=dien thoai
    @GetMapping("/category/name")
    public List<Product> filterByCategoryName(@RequestParam(name = "name") String name) {
        return productService.filterByCategoryName(name);
    }
    // http://localhost:8080/api/products/most-expensive
    @GetMapping("/most-expensive")
    public Product findMostExpensive() {
        return productService.findMostExpensive();
    }
    // http://localhost:8080/api/product/latest
    @GetMapping("/latest")
    public List<Product> findTop3Newest() {
        return productService.findTop3Newest();
    }

//   {
//        "name": "iPhone 15 Pro",
//            "price": 25000000,
//            "description": "Điện thoại Apple chính hãng",
//            "category": {
//        "categoryId": 1
//    }
//    }

}
