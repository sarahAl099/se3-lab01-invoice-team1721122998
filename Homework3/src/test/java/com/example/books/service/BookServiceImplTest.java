package com.example.books.service;

import com.example.books.repository.InMemoryBookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookServiceImplTest {

    private BookServiceImpl bookService;

    @BeforeEach
    void setUp() {
        bookService = new BookServiceImpl(new InMemoryBookRepository());
    }

    @Test
    void addsBookAndAssignsAnId() {
        var book = bookService.addBook(new BookService.CreateBookRequest(
                "Clean Code", "Robert C. Martin", "9780132350884", 2008));

        assertEquals(1L, book.id());
        assertEquals("Clean Code", book.title());
        assertEquals(1, bookService.getAllBooks().size());
    }

    @Test
    void rejectsBlankTitle() {
        var request = new BookService.CreateBookRequest("  ", "Author", null, null);

        assertThrows(IllegalArgumentException.class, () -> bookService.addBook(request));
    }

    @Test
    void rejectsBlankAuthor() {
        var request = new BookService.CreateBookRequest("Title", "  ", null, null);

        assertThrows(IllegalArgumentException.class, () -> bookService.addBook(request));
    }

    @Test
    void deletingUnknownIdReportsNotFound() {
        assertThrows(BookNotFoundException.class, () -> bookService.deleteBook(404L));
    }
}
