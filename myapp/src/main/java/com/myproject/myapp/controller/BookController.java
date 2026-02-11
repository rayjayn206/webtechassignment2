package com.myproject.myapp.controller;

import com.myproject.myapp.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    
    private List<Book> books = new ArrayList<>(Arrays.asList(
        new Book(1L, "Clean Code", "Robert Martin", "978-0132350884", 2008),
        new Book(2L, "Effective Java", "Joshua Bloch", "978-0134685991", 2018),
        new Book(3L, "Design Patterns", "Gang of Four", "978-0201633610", 1994)
    ));

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = books.stream().filter(b -> b.getId().equals(id)).findFirst();
        return book.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
        List<Book> results = books.stream()
            .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
            .toList();
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        if (books.isEmpty()) {
            book.setId(1L);
        } else {
            Long maxId = books.stream().mapToLong(Book::getId).max().orElse(0L);
            book.setId(maxId + 1);
        }
        books.add(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        boolean removed = books.removeIf(b -> b.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
