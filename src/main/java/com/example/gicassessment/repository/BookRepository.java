package com.example.gicassessment.repository;

import com.example.gicassessment.entities.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Integer> {

    // Only active books
    @Query("SELECT b FROM Book b WHERE b.status = 1")
    Page<Book> findAllActive(Pageable pageable);

    @Query("""
           SELECT b FROM Book b
           WHERE b.status = 1
             AND (LOWER(b.title) LIKE LOWER(CONCAT('%', :term, '%'))
               OR LOWER(b.author) LIKE LOWER(CONCAT('%', :term, '%')))
           """)
    Page<Book> searchActive(String term, Pageable pageable);
    // Only active book by id
    Optional<Book> findByIdAndStatus(Integer id, Integer status);
}
