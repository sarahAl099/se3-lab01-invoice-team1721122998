package com.example.books.service;

import com.example.books.model.Book;

import java.util.List;

/** Business operations for books. */
public interface BookService {

    List<Book> getAllBooks();

    Book addBook(CreateBookRequest request);

    void deleteBook(Long id);

    record CreateBookRequest(String title, String author, String isbn, Integer publishedYear) {
    }
}
