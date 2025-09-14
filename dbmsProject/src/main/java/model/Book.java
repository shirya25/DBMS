package model;


public class Book {
private int bookId;
private String title;
private String author;
private int publisherId;
private int copies;


// getters and setters
public int getBookId() { return bookId; }
public void setBookId(int bookId) { this.bookId = bookId; }
public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }
public String getAuthor() { return author; }
public void setAuthor(String author) { this.author = author; }
public int getPublisherId() { return publisherId; }
public void setPublisherId(int publisherId) { this.publisherId = publisherId; }
public int getCopies() { return copies; }
public void setCopies(int copies) { this.copies = copies; }
}