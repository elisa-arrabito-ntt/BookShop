package com.bookshop.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PublisherCreateRequest {
    @NotBlank(message = "Publisher name is required")
    @Schema(description = "Publisher name", example = "Mondadori")
    private String name;

    @NotBlank(message = "Publisher address is required")
    @Schema(description = "Publisher address", example = "Via Monte Nero, 10, Milan")
    private String address;
}