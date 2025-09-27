package com.library.model;

import java.math.BigDecimal;

/**
 * This class represents a fine record from the 'fines' table.
 */
public class Fine {

    private int fineId;
    private int borrowId;
    private BigDecimal amount;
    private String paid; // Corresponds to VARCHAR(10) in DB

    // Default constructor
    public Fine() {
    }

    // --- Getters and Setters ---

    public int getFineId() {
        return fineId;
    }

    public void setFineId(int fineId) {
        this.fineId = fineId;
    }

    public int getBorrowId() {
        return borrowId;
    }

    public void setBorrowId(int borrowId) {
        this.borrowId = borrowId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaid() {
        return paid;
    }

    public void setPaid(String paid) {
        this.paid = paid;
    }
}
