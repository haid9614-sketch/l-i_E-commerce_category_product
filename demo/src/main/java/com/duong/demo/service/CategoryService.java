package com.duong.demo.service;
import com.duong.demo.entity.Category;
import com.duong.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepository;
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }
    public Category findById(int id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("khong tim thay danh muc"));
    }
    public void deleteCategory(int id) {
        categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("khong tim thay danh muc"));
        categoryRepository.deleteById(id);
    }
}
