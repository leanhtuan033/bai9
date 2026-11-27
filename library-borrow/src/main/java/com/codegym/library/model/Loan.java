package com.codegym.library.model;

import java.time.LocalDateTime;

// Một lượt mượn sách, gắn với mã mượn sách 5 chữ số
public class Loan {
    private final String code;
    private final Long bookId;
    private final String bookTitle;
    private final LocalDateTime borrowedAt;
    // Số lượng sách còn lại ngay sau thao tác (mượn hoặc trả) gần nhất
    private int remainingQuantity;

    public Loan(String code, Long bookId, String bookTitle) {
        this.code = code;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.borrowedAt = LocalDateTime.now();
    }

    public String getCode() { return code; }
    public Long getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public LocalDateTime getBorrowedAt() { return borrowedAt; }

    public int getRemainingQuantity() { return remainingQuantity; }
    public void setRemainingQuantity(int remainingQuantity) { this.remainingQuantity = remainingQuantity; }
}
