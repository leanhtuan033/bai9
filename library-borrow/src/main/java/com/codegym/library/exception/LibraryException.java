package com.codegym.library.exception;

// Lớp cha của các lỗi nghiệp vụ trong thư viện
public class LibraryException extends RuntimeException {
    public LibraryException(String message) {
        super(message);
    }
}
