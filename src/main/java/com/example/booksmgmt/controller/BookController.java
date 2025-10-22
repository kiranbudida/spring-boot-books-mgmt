package com.example.booksmgmt.controller;

import com.example.booksmgmt.dto.BookDTO;
import com.example.booksmgmt.entity.Book;
import com.example.booksmgmt.mapper.BookMapper;
import com.example.booksmgmt.service.BookService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    private static final Logger log = LoggerFactory.getLogger(BookController.class);
    private final BookService bookService;
    private final BookMapper mapper;

    public BookController(BookService service, BookMapper mapper) {
        this.bookService = service;
        this.mapper = mapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        log.info("Fetching book with id {} ", id);
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(mapper.toDto(book));
    }

    @GetMapping
    public ResponseEntity<Page<BookDTO>> getAllBooks(Pageable pageable) {
        log.info("Fetching all the books");
        Page<BookDTO> pages = bookService.getAllBooks(pageable).map(mapper::toDto);
        return ResponseEntity.ok(pages);
    }

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@Valid @RequestBody BookDTO bookDTO) {
        log.info("Creating a book");
        Book createdBook = bookService.createBook(mapper.toEntity(bookDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(createdBook));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id,
                                           @Valid @RequestBody BookDTO bookDTO){
        log.info("Updating the book with the id {} ", id);
        Book updatedBook = bookService.updateBook(id, mapper.toEntity(bookDTO));
        return ResponseEntity.ok(mapper.toDto(updatedBook));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        log.info("Deleting the book with id {} ", id);
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<BookDTO>> searchBooks(@RequestParam("title") String title, Pageable pageable) {
        log.info("Searching the books with title contains {} ", title);
        Page<BookDTO> books = bookService.searchBooks(title, pageable).map(mapper::toDto);
        return ResponseEntity.ok(books);
    }
}
