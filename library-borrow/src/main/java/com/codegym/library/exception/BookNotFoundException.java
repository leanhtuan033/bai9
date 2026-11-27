package com.codegym.library.exception;

public class BookNotFoundException extends LibraryException {
    public BookNotFoundException(Long id) {
        super("Không tìm thấy đầu sách có mã " + id);
    }
}
