package com.codegym.library.controller;

import com.codegym.library.model.Loan;
import com.codegym.library.service.IBookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LibraryController {

    private final IBookService bookService;

    public LibraryController(IBookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String list(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "books";
    }

    @GetMapping("/books/{id}")
    public String detail(@PathVariable("id") Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        return "detail";
    }

    @PostMapping("/books/{id}/borrow")
    public String borrow(@PathVariable("id") Long id, Model model) {
        Loan loan = bookService.borrow(id);
        model.addAttribute("loan", loan);
        return "borrow-success";
    }

    @GetMapping("/return")
    public String showReturnForm() {
        return "return";
    }

    @PostMapping("/return")
    public String returnBook(@RequestParam("code") String code, Model model) {
        Loan loan = bookService.returnBook(code);
        model.addAttribute("loan", loan);
        return "return-success";
    }
}
