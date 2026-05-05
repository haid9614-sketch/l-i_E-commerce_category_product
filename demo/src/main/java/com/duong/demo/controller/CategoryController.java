package com.duong.demo.controller;
import com.duong.demo.entity.Category;
import com.duong.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    CategoryService categoryService;
    // http://localhost:8080/api/categories
    @GetMapping
    public List<Category> getAll() {
        return categoryService.findAll();
    }
    @PostMapping
    public String addCategory(@RequestBody Category category) {
        categoryService.addCategory(category);
        return "Da them danh muc san pham thanh cong!!";
    }
    @GetMapping("/{id}")
    public Category findById(@PathVariable("id") int id) {
        return categoryService.findById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") int id) {
        categoryService.deleteCategory(id);
    }

}
