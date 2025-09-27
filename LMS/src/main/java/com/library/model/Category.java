package com.library.model;

/**
 * This class represents a category from the 'category' table.
 */
public class Category {

    private int categoryId;
    private String categoryName;

    // Default constructor
    public Category() {
    }

    // --- Getters and Setters ---

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
