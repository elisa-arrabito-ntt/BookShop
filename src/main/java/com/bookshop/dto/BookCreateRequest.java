package com.bookshop.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookCreateRequest {

    @Schema(description = "Book title", example = "Clean Code")
    @NotBlank(message = "Book title is required")
    private String title;

    @Schema(description = "Book price", example = "29.99")
    @NotNull(message = "Book price is required")
    @Positive(message = "Book price must be positive")
    private Double price;

    @Schema(description = "Number of pages", example = "464")
    @NotNull(message = "Number of pages is required")
    @Positive(message = "Number of pages must be positive")
    private Integer numberOfPages;

    @Schema(description = "Quantity available in stock", example = "50")
    @NotNull(message = "Book quantity is required")
    @PositiveOrZero(message = "Book quantity cannot be negative")
    private Integer quantity;

    @Schema(description = "Author ID", example = "1")
    @NotNull(message = "Author id is required")
    private Long authorId;

    @Schema(description = "Publisher ID", example = "1")
    @NotNull(message = "Publisher id is required")
    private Long publisherId;
}