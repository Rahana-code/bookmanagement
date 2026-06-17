package com.example.spring_book.service;

import java.util.List;

import com.example.spring_book.entity.Book;

public interface BookService {

    Book addBook(Book book);

    List<Book> getAllBooks();

    Book getBookById(int id);

    Book updateBook(int id, Book book);

    String deleteBook(int id);
}