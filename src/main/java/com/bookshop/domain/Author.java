package com.bookshop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Entity
@Getter
@Setter
@NoArgsConstructor
public class Author {
    // generazione automatica dell'id' come chiave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private java.time.LocalDate birthDate;

    // Relazione OneToMany con i libri: un autore può scrivere più libri
    // "author" è il nome del campo nella classe Book che mappa questa relazione
    // cascade = CascadeType.ALL significa che le operazioni sul Author si propagano ai libri associati
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Book> books = new ArrayList<>();

}
