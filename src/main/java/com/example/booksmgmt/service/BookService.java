package com.example.booksmgmt.service;

import com.example.booksmgmt.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    Book createBook(Book book);
    Book updateBook(Long id, Book book);
    Book getBookById(Long id);
    Page<Book> getAllBooks(Pageable pageable);
    void deleteBook(Long id);
    Page<Book> searchBooks(String title, Pageable pageable);
}
