package com.bookshop.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class PublisherResponse {
    @Schema(description = "Unique publisher ID", example = "1")
    private Long id;

    @Schema(description = "Publisher name", example = "Mondadori")
    private String name;

    @Schema(description = "Publisher address", example = "Via Privata")
    private String address;
}