package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/")
    public List<Book> getAllBooks() {
        return new ArrayList<>(bookRepository.findAll());
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable("id") long id) {
        Optional<Book> bookData = bookRepository.findById(id);
        if (bookData.isPresent()) return bookData.get();
        else throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/")
    public Book createBook(@RequestBody Book book) {
        return bookRepository.save(new Book(book.getTitle(), book.getAuthor(), book.getIsbn(), book.getPublishYear(), book.isAvailable()));
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable("id") long id, @RequestBody Book book) {
        Optional<Book> bookData = bookRepository.findById(id);
        if (bookData.isPresent()) {
            Book _book = bookData.get();
            _book.setTitle(book.getTitle());
            _book.setAuthor(book.getAuthor());
            _book.setIsbn(book.getIsbn());
            _book.setPublishYear(book.getPublishYear());
            _book.setAvailable(book.isAvailable());
            return bookRepository.save(_book);
        } else throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public HttpStatus deleteBook(@PathVariable("id") long id) {
        bookRepository.deleteById(id);
        return HttpStatus.NO_CONTENT;
    }

    @GetMapping("/search")
    public List<Book> findByContent(@RequestParam(name = "title") String fragment) {
        return bookRepository.findByTitleContaining(fragment);
    }
}