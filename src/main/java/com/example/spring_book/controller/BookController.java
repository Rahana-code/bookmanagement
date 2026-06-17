package com.example.spring_book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.spring_book.dto.BookRequestDTO;
import com.example.spring_book.dto.BookResponseDTO;
import com.example.spring_book.dto.ErrorResponseDTO;
import com.example.spring_book.service.BookService;
import com.example.spring_book.validation.BookValidation;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody BookRequestDTO dto) {

        String error = BookValidation.validateBook(dto);

        if (error != null) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponseDTO(error));
        }

        return ResponseEntity.ok(service.addBook(dto));
    }

    @GetMapping
    public List<BookResponseDTO> getAllBooks() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable int id) {

        BookResponseDTO book = service.getBookById(id);

        if (book == null) {
            return ResponseEntity.status(404)
                    .body(new ErrorResponseDTO("Book not found"));
        }

        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}")
    public BookResponseDTO updateBook(
            @PathVariable int id,
            @RequestBody BookRequestDTO dto) {

        return service.updateBook(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {

        return service.deleteBook(id);
    }
}