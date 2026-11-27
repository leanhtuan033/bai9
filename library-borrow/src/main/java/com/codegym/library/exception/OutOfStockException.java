package com.codegym.library.exception;

public class OutOfStockException extends LibraryException {
    public OutOfStockException(String title) {
        super("Sách \"" + title + "\" đã hết, hiện không thể mượn.");
    }
}
