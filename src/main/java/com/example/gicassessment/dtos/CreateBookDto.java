package com.example.gicassessment.dtos;

import com.example.gicassessment.helpers.Isbn13;
import jakarta.persistence.Column;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CreateBookDto {

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank
    @Size(max = 50, message = "Author name must not exceed 50 characters")
    /*
    @Pattern(
            regexp = "^[A-Za-z]+(?:[\\s'-][A-Za-z]+|\\s[A-Za-z]\\.)*$",
            message = "Author name must contain letters and may include spaces, initials (e.g. C.), apostrophes, or hyphens"
    )
    */
    @Column(nullable = false, length = 50)
    private String author;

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
}
