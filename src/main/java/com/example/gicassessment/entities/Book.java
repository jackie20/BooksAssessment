package com.example.gicassessment.entities;

import com.example.gicassessment.helpers.Isbn13;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import java.time.Instant;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank
    @Size(max = 50, message = "Author name must not exceed 50 characters")
    @Pattern(
            regexp = "^[A-Za-z]+([ '.-][A-Za-z]+)*$",
            message = "Author name must contain only letters, spaces, apostrophes, dots, or hyphens"
    )
    @Column(nullable = false, length = 50)
    private String author;

    @Column(nullable = false, unique = true, length = 13)
    private String isbn;

    @JsonProperty(access = Access.READ_ONLY)
    @Column(nullable = false, updatable = false)
    private Long dateCreated;


    @Column(nullable = false)
    @JsonProperty(access = Access.READ_ONLY)
    private Integer status = 1;


    @PrePersist
    public void prePersist() {
        if (dateCreated == null) dateCreated = System.currentTimeMillis();
        if (isbn == null || isbn.isBlank()) isbn = Isbn13.generate();
        if (status == null) status = 1;
    }

    public Integer getId() {
        return id;
    }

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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Long  getDateCreated() {
        return dateCreated;
    }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}