package com.example.spring_book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.spring_book.dto.BookRequestDTO;
import com.example.spring_book.dto.BookResponseDTO;
import com.example.spring_book.entity.Book;
import com.example.spring_book.repository.BookRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository repo;

    @PostMapping
    public BookResponseDTO addBook(
            @Valid @RequestBody BookRequestDTO request) {

        Book book = new Book();

        book.setBookid(request.getBookid());
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        book.setPassword(request.getPassword());

        Book savedBook = repo.save(book);

        BookResponseDTO response =
                new BookResponseDTO();

        
        response.setBookid(savedBook.getBookid());
        response.setTitle(savedBook.getTitle());
        response.setAuthor(savedBook.getAuthor());
        response.setPrice(savedBook.getPrice());

        return response;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id,
                           @RequestBody Book book) {

        book.setBookid(id);

        return repo.save(book);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {

        repo.deleteById(id);

        return "Book Deleted Successfully";
    }
}