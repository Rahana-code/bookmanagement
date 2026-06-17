package com.example.spring_book.validation;

import com.example.spring_book.dto.BookRequestDTO;
import com.example.spring_book.exception.BookValidationException;

public class BookValidation {

    public static void validateBook(BookRequestDTO dto) {

        if (dto.getBookid() <= 0) {
            throw new BookValidationException("Book ID must be greater than 0");
        }

        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            throw new BookValidationException("Title cannot be empty");
        }

        if (dto.getAuthor() == null || dto.getAuthor().trim().isEmpty()) {
            throw new BookValidationException("Author cannot be empty");
        }

        if (dto.getPrice() <= 0) {
            throw new BookValidationException("Price must be greater than 0");
        }
    }
}