package com.example.spring_book.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.spring_book.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

    @Query("SELECT b FROM Book b WHERE b.author = :author AND b.price > :price")
    List<Book> findBooksByAuthorAndPriceGreaterThan(
            @Param("author") String author,
            @Param("price") double price
    );
}