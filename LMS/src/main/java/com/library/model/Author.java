package com.library.model;

/**
 * This class represents an author from the 'authors' table.
 */
public class Author {

    private int authorId;
    private String authorName;

    // Default constructor
    public Author() {
    }

    // --- Getters and Setters ---

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
}
