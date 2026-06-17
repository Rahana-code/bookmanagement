package com.example.spring_book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class BookRequestDTO {

    @NotBlank(message="Title cannot be empty")
    private String title;

    @NotBlank(message="Author cannot be empty")
    private String author;

    @Positive(message="Price must be greater than 0")
    private double price;
    
    @Positive(message="id must be greater than 0")
    private int bookid;
    
    public int getBookid() {
		return bookid;
	}

	public void setBookid(int bookid) {
		this.bookid = bookid;
	}

	private String password;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

    
}