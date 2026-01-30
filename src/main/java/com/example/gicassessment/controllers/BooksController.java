package com.example.gicassessment.controllers;

import com.example.gicassessment.dtos.CreateBookDto;
import com.example.gicassessment.dtos.UpdateBookDto;
import com.example.gicassessment.entities.Book;
import com.example.gicassessment.helpers.ApiResponse;
import com.example.gicassessment.services.BookService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BookService bookService;

    public BooksController(BookService bookService) {
        this.bookService = bookService;
    }

    // POST /books - Add a new book
    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(@Valid @RequestBody CreateBookDto dto) {
        Book createdBook = bookService.createBook(dto);
        return ResponseEntity.ok(ApiResponse.success("Book created successfully", createdBook));
    }

    // GET /books/{id} - Get details of a specific book
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable Integer id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(ApiResponse.success("Book retrieved successfully", book));
    }

    // PUT /books/{id} - Update a book
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(
            @PathVariable Integer id,
            @Valid @RequestBody UpdateBookDto dto
    ) {
        Book updated = bookService.updateBook(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Book updated successfully", updated));
    }

    // DELETE /books/{id} - Soft delete a book
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(ApiResponse.success("Book deleted successfully", null));
    }

    // GET /books - List all books (active only) with pagination/sorting + search
    @GetMapping
    public ResponseEntity<ApiResponse<Page<Book>>> listBooks(
            @RequestParam(name = "search", required = false) String search,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        Page<Book> result = bookService.listActiveBooks(search, pageable);
        return ResponseEntity.ok(ApiResponse.success("Books retrieved successfully", result));
    }
}
