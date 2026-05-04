package com.duong.demo.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private int productId;
    @Column(name = "name")
    private String name;
    @Column(name = "price")
    private double price;
    @Column(name = "description")
    private String description;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    public Product() {}
    public Product(String name, double price, String description, Category category) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
    }
    public Product(int productId, String name, double price, String description, Category category) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
    }
    public Category getCategory() {return category;}
    public void setCategory_id(Category category_id) {this.category = category;}
    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}
    public double getPrice() {return price;}
    public void setPrice(double price) {this.price = price;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public int getProduct_id() {return productId;}
    public void setProduct_id(int productId) {this.productId = productId;}
    @Override
    public String toString() {
        return "ID san pham: " + this.productId + " | ten san pham: " + this.name + " | gia: "
                + this.price + " VND | mo ta: " + this.description +
                " danh muc san pham: " + this.category.getName();
    }
}
