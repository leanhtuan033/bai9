package com.codegym.library.service;

import com.codegym.library.model.Book;
import com.codegym.library.model.Loan;

import java.util.List;

public interface IBookService {
    List<Book> findAll();

    Book findById(Long id);

    // Mượn sách: giảm số lượng 1, trả về lượt mượn kèm mã 5 chữ số
    Loan borrow(Long bookId);

    // Trả sách theo mã mượn: tăng số lượng 1
    Loan returnBook(String code);
}
