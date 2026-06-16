package com.example.spring_book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_book.entity.Book;

public interface BookRepository
        extends JpaRepository<Book, Integer> {

}