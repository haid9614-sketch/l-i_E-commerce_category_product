package com.duong.demo.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "category")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private int categoryId;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    public Category() {}
    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }
    public Category(int categoryId, String name, String description) {
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
    }
    public String getDescription() {return description;}
    public String getName() {return name;}
    public int getCategoryId() {return categoryId;}
    public void setDescription(String description) {this.description = description;}
    public void setName(String name) {this.name = name;}
    public void setCategoryId(int categoryId) {this.categoryId = categoryId;}
    @Override
    public String toString() {
        return "ID danh muc: " + this.categoryId + " | ten danh muc: " + this.name +
                " | mo ta: " + this.description;
    }
}
