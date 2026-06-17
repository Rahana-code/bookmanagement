package com.example.spring_book.validation;

import com.example.spring_book.dto.BookRequestDTO;

public class BookValidation {

    public static String validateBook(BookRequestDTO dto) {

        if(dto.getBookid() <= 0) {
            return "Book ID must be greater than 0";
        }

        if(dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            return "Title cannot be empty";
        }

        if(dto.getAuthor() == null || dto.getAuthor().trim().isEmpty()) {
            return "Author cannot be empty";
        }

        if(dto.getPrice() <= 0) {
            return "Price must be greater than 0";
        }

        return null;
    }
}