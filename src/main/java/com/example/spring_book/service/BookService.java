package com.example.spring_book.service;

import java.util.List;

import com.example.spring_book.dto.BookRequestDTO;
import com.example.spring_book.dto.BookResponseDTO;

public interface BookService {

    BookResponseDTO addBook(BookRequestDTO dto);

    List<BookResponseDTO> getAllBooks();

    BookResponseDTO getBookById(int id);

    BookResponseDTO updateBook(int id, BookRequestDTO dto);

    String deleteBook(int id);

    List<BookResponseDTO> getBooksByAuthorAndPrice(String author, double price);
}