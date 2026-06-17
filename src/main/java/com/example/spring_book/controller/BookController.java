package com.example.spring_book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.spring_book.dto.BookRequestDTO;
import com.example.spring_book.dto.BookResponseDTO;
import com.example.spring_book.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public BookResponseDTO addBook(
            @Valid @RequestBody BookRequestDTO dto) {

        return service.addBook(dto);
    }

    @GetMapping
    public List<BookResponseDTO> getAllBooks() {

        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookResponseDTO getBookById(
            @PathVariable int id) {

        return service.getBookById(id);
    }

    @PutMapping("/{id}")
    public BookResponseDTO updateBook(
            @PathVariable int id,
            @Valid @RequestBody BookRequestDTO dto) {

        return service.updateBook(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(
            @PathVariable int id) {

        return service.deleteBook(id);
    }
}