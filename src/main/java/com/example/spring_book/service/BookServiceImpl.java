package com.example.spring_book.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring_book.entity.Book;
import com.example.spring_book.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository repo;

    @Override
    public Book addBook(Book book) {
        return repo.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    @Override
    public Book getBookById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Book updateBook(int id, Book book) {
        book.setBookid(id);
        return repo.save(book);
    }

    @Override
    public String deleteBook(int id) {
        repo.deleteById(id);
        return "Book Deleted Successfully";
    }
}
