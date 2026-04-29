package com.college.resourcebooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resource_category")
public class ResourceCategory {

    @Id
    private String categoryId;

    private String categoryName;

    public ResourceCategory() {}

    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
}