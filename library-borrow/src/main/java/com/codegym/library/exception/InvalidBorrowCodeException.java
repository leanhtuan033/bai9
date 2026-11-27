package com.codegym.library.exception;

public class InvalidBorrowCodeException extends LibraryException {
    public InvalidBorrowCodeException() {
        super("Mã mượn sách không đúng hoặc sách đã được trả. Không thể trả sách.");
    }
}
