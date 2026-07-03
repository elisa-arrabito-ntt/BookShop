package com.bookshop.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthorResponse {
    @Schema(description = "Identificativo univoco dell'autore.", example = "1")
    private Long id;

    @Schema(description = "Nome dell'autore.", example = "Italo")
    private String firstName;

    @Schema(description = "Cognome dell'autore.", example = "Calvino")
    private String lastName;

    @Schema(description = "Data di nascita dell'autore.", example = "1923-10-15")
    private LocalDate birthDate;
}