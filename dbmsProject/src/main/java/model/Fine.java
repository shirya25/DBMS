package model;


public class Fine {
private int fineId;
private int borrowId;
private double amount;
private boolean paid;


// getters and setters
public int getFineId() { return fineId; }
public void setFineId(int fineId) { this.fineId = fineId; }
public int getBorrowId() { return borrowId; }
public void setBorrowId(int borrowId) { this.borrowId = borrowId; }
public double getAmount() { return amount; }
public void setAmount(double amount) { this.amount = amount; }
public boolean isPaid() { return paid; }
public void setPaid(boolean paid) { this.paid = paid; }
}