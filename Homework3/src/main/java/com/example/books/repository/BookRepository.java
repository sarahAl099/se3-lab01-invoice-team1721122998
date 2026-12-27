package com.example.books.repository;

import com.example.books.model.Book;

import java.util.List;
import java.util.Optional;

/** Storage boundary for books. The current implementation keeps data in memory. */
public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findById(Long id);

    Book save(Book book);

    boolean deleteById(Long id);
}
