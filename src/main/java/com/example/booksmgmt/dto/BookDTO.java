package com.example.booksmgmt.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookDTO {
    @NotBlank(message = "Title should not be empty")
    @Pattern(regexp = "^[a-zA-Z0-9\\s]+$", message = "Title should contains only alphanumeric characters and spaces")
    private String title;

    @NotBlank(message = "Author should not be empty")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Author should contain only alphabets and spaces")
    private String author;

    private String isbn;

    private LocalDate publishedDate;

    @Min(value = 0, message = "Available copies should be a positive number")
    private int availableCopies;

}
