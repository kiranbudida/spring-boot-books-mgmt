package com.example.booksmgmt.service;

import com.example.booksmgmt.entity.Book;
import com.example.booksmgmt.exception.ResourceNotFoundException;
import com.example.booksmgmt.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookServiceImpl implements BookService {
    private final BookRepository repo;

    public BookServiceImpl(BookRepository repository) {
        this.repo = repository;
    }

    @Override
    public Book createBook(Book book) {
        return repo.save(book);
    }

    @Override
    public Book updateBook(Long id, Book book) {

        return repo.findById(id)
                .map(e->{
                    e.setTitle(book.getTitle());
                    e.setAuthor(book.getAuthor());
                    e.setIsbn(book.getIsbn());
                    e.setPublishedDate(book.getPublishedDate());
                    e.setAvailableCopies(book.getAvailableCopies());
                    return repo.save(e);
                })
                .orElseThrow(()->
                        new ResourceNotFoundException("Resource is not found with the id: "+id));
    }

    @Override
    public Book getBookById(Long id) {

        return repo.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Resource is not found with the id: "+id));
    }

    @Override
    public Page<Book> getAllBooks(Pageable pageable) {

        return repo.findAll(pageable);
    }

    @Override
    public void deleteBook(Long id) {

        Book book = repo.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Resource is not found with id: "+id));
        repo.delete(book);
    }

    @Override
    public Page<Book> searchBooks(String title, Pageable pageable) {
        if (title == null || title.isBlank()) {
            return repo.findAll(pageable);
        }

        return repo.findByTitleContainingIgnoreCase(title, pageable);
    }
}
