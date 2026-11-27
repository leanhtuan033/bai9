package com.codegym.library.service.impl;

import com.codegym.library.exception.BookNotFoundException;
import com.codegym.library.exception.InvalidBorrowCodeException;
import com.codegym.library.exception.OutOfStockException;
import com.codegym.library.model.Book;
import com.codegym.library.model.Loan;
import com.codegym.library.service.IBookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class BookService implements IBookService {

    // Lưu trong bộ nhớ (mất khi tắt ứng dụng)
    private final List<Book> books = new ArrayList<>();
    // Các lượt mượn chưa trả, key là mã mượn sách
    private final Map<String, Loan> activeLoans = new HashMap<>();

    public BookService() {
        books.add(new Book(1L, "Lập trình Java cơ bản", "Nguyễn Văn A", 3));
        books.add(new Book(2L, "Spring Boot thực chiến", "Trần Thị B", 2));
        books.add(new Book(3L, "Cấu trúc dữ liệu và giải thuật", "Lê Văn C", 1));
        books.add(new Book(4L, "Cơ sở dữ liệu MySQL", "Phạm Thị D", 5));
        books.add(new Book(5L, "Clean Code", "Robert C. Martin", 4));
    }

    @Override
    public synchronized List<Book> findAll() {
        return books;
    }

    @Override
    public synchronized Book findById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @Override
    public synchronized Loan borrow(Long bookId) {
        Book book = findById(bookId);
        if (book.getQuantity() <= 0) {
            throw new OutOfStockException(book.getTitle());
        }
        book.setQuantity(book.getQuantity() - 1);

        Loan loan = new Loan(generateCode(), book.getId(), book.getTitle());
        loan.setRemainingQuantity(book.getQuantity());
        activeLoans.put(loan.getCode(), loan);
        return loan;
    }

    @Override
    public synchronized Loan returnBook(String code) {
        String trimmed = code == null ? "" : code.trim();
        Loan loan = activeLoans.remove(trimmed);
        if (loan == null) {
            throw new InvalidBorrowCodeException();
        }
        Book book = findById(loan.getBookId());
        book.setQuantity(book.getQuantity() + 1);
        loan.setRemainingQuantity(book.getQuantity());
        return loan;
    }

    // Sinh mã mượn sách ngẫu nhiên gồm 5 chữ số, không trùng với mã đang dùng
    private String generateCode() {
        String code;
        do {
            code = String.format("%05d", ThreadLocalRandom.current().nextInt(100000));
        } while (activeLoans.containsKey(code));
        return code;
    }
}
