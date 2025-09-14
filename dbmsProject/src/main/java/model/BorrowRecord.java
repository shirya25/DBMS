package model;


import java.sql.Date;


public class BorrowRecord {
private int borrowId;
private int studentId;
private int bookId;
private Date borrowDate;
private Date dueDate;
private Date returnDate;
private String status;


// getters and setters
public int getBorrowId() { return borrowId; }
public void setBorrowId(int borrowId) { this.borrowId = borrowId; }
public int getStudentId() { return studentId; }
public void setStudentId(int studentId) { this.studentId = studentId; }
public int getBookId() { return bookId; }
public void setBookId(int bookId) { this.bookId = bookId; }
public Date getBorrowDate() { return borrowDate; }
public void setBorrowDate(Date borrowDate) { this.borrowDate = borrowDate; }
public Date getDueDate() { return dueDate; }
public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
public Date getReturnDate() { return returnDate; }
public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }
}