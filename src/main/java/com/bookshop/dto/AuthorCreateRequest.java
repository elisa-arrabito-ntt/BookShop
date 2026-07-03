package com.bookshop.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthorCreateRequest {

    @Schema(description = "Author first name.", example = "Italo")
    @NotBlank(message = "Author first name is required")
    private String firstName;

    @Schema(description = "Author last name.", example = "Calvino")
    @NotBlank(message = "Author last name is required")
    private String lastName;

    @Schema(description = "Author birth date.", example = "1923-10-15")
    @NotNull(message = "Author birth date is required")
    @Past(message = "Author birth date must be in the past")
    private LocalDate birthDate;

}