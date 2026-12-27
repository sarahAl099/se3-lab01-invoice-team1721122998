package com.example.books.service;

import com.example.books.model.Book;
import com.example.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(CreateBookRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required.");
        }
        if (request.title() == null || request.title().isBlank()) {
            throw new IllegalArgumentException("Book title must not be empty.");
        }
        if (request.author() == null || request.author().isBlank()) {
            throw new IllegalArgumentException("Book author must not be empty.");
        }

        return bookRepository.save(new Book(null, request.title().trim(), request.author().trim(),
                request.isbn(), request.publishedYear()));
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.deleteById(id)) {
            throw new BookNotFoundException(id);
        }
    }
}
