package com.codegym.library.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

// Bắt các lỗi nghiệp vụ (hết sách, sai mã, không tìm thấy sách) và hiện màn hình lỗi
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LibraryException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleLibraryException(LibraryException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error-page";
    }
}
