package com.example.spring_book.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.spring_book.dto.BookRequestDTO;
import com.example.spring_book.dto.BookResponseDTO;
import com.example.spring_book.entity.Book;
import com.example.spring_book.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository repo;

    @Override
    @CacheEvict(value = "books", allEntries = true)
    public BookResponseDTO addBook(BookRequestDTO dto) {

        Book book = new Book();

        book.setBookid(dto.getBookid());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());
        book.setPassword(dto.getPassword());

        Book savedBook = repo.save(book);

        return convertToResponseDTO(savedBook);
    }

    @Override
    @Cacheable("books")
    public List<BookResponseDTO> getAllBooks() {

        return repo.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = "book", key = "#id")
    public BookResponseDTO getBookById(int id) {

        Book book = repo.findById(id).orElse(null);

        if (book == null) {
            return null;
        }

        return convertToResponseDTO(book);
    }

    @Override
    @CacheEvict(value = {"books", "book"}, allEntries = true)
    public BookResponseDTO updateBook(int id, BookRequestDTO dto) {

        Book book = new Book();

        book.setBookid(id);
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());
        book.setPassword(dto.getPassword());

        Book updatedBook = repo.save(book);

        return convertToResponseDTO(updatedBook);
    }

    @Override
    @CacheEvict(value = {"books", "book"}, allEntries = true)
    public String deleteBook(int id) {

        repo.deleteById(id);

        return "Book Deleted Successfully";
    }

    @Override
    public List<BookResponseDTO> getBooksByAuthorAndPrice(String author, double price) {

        return repo.findBooksByAuthorAndPriceGreaterThan(author, price)
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    private BookResponseDTO convertToResponseDTO(Book book) {

        BookResponseDTO response = new BookResponseDTO();

        response.setBookid(book.getBookid());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setPrice(book.getPrice());

        return response;
    }
}