package com.library.model;

/**
 * This class represents a librarian from the 'librarian' table.
 */
public class Librarian {

    private int librarianId;
    private String librarianName;
    private String librarianEmail;

    // Default constructor
    public Librarian() {
    }

    // --- Getters and Setters ---

    public int getLibrarianId() {
        return librarianId;
    }

    public void setLibrarianId(int librarianId) {
        this.librarianId = librarianId;
    }

    public String getLibrarianName() {
        return librarianName;
    }

    public void setLibrarianName(String librarianName) {
        this.librarianName = librarianName;
    }

    public String getLibrarianEmail() {
        return librarianEmail;
    }

    public void setLibrarianEmail(String librarianEmail) {
        this.librarianEmail = librarianEmail;
    }
}
