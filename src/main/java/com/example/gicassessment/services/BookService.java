package com.example.gicassessment.services;

import com.example.gicassessment.dtos.CreateBookDto;
import com.example.gicassessment.dtos.UpdateBookDto;
import com.example.gicassessment.entities.Book;
import com.example.gicassessment.helpers.NotFoundException;
import com.example.gicassessment.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // a) Create book (ACTIVE by default)
    public Book createBook(CreateBookDto dto) {
        Book book = new Book();
        book.setTitle(normalize(dto.getTitle()));
        book.setAuthor(normalize(dto.getAuthor()));
        // status defaults to 1 in entity
        // isbn/dateCreated generated in @PrePersist
        return bookRepository.save(book);
    }

    // b) Get book by ID (ONLY active)
    @Transactional(readOnly = true)
    public Book getBookById(Integer id) {
        return bookRepository.findByIdAndStatus(id, 1)
                .orElseThrow(() -> new NotFoundException("Active book not found with id: " + id));
    }

    // c) Update book (ONLY active)
    public Book updateBook(Integer id, UpdateBookDto dto) {
        Book existing = getBookById(id);

        if (dto.getTitle() != null && !dto.getTitle().isBlank()) {
            existing.setTitle(normalize(dto.getTitle()));
        }
        if (dto.getAuthor() != null && !dto.getAuthor().isBlank()) {
            existing.setAuthor(normalize(dto.getAuthor()));
        }

        // Do NOT allow status changes here (soft delete should be the only way to deactivate)
        return bookRepository.save(existing);
    }

    // d) Soft delete (status = 0)
    public void deleteBook(Integer id) {
        Book book = getBookById(id);
        book.setStatus(0);
        bookRepository.save(book);
    }

    // e) Get all active books only + pagination + sorting + search
    @Transactional(readOnly = true)
    public Page<Book> listActiveBooks(String search, Pageable pageable) {

        if (search == null || search.isBlank()) {
            return bookRepository.findAllActive(pageable);
        }

        String keyword = search.trim().toLowerCase();
        return bookRepository.searchActive(keyword, pageable);
    }

    private String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }
}
