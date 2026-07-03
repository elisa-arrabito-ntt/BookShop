package com.bookshop.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BookResponse {

    @Schema(description = "Unique book ID", example = "1")
    private Long id;

    @Schema(description = "Book title", example = "Clean Code")
    private String title;

    @Schema(description = "Book price", example = "29.99")
    private Double price;

    @Schema(description = "Number of pages", example = "464")
    private Integer numberOfPages;

    @Schema(description = "Available stock quantity", example = "50")
    private Integer quantity;

    @Schema(description = "Book author")
    private AuthorResponse author;

    @Schema(description = "Book publisher")
    private PublisherResponse publisher;
}