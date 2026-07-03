package com.bookshop.domain;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private Double price;
    private Integer numberOfPages;
    private Integer quantity;

    // Relazione ManyToOne con Author: molti libri possono avere lo stesso autore
    @ManyToOne
    @JoinColumn(name = "author_id") // nome della colonna foreign key nella tabella Book
    private Author author;

    // Relazione ManyToOne con Publisher: molti libri possono avere lo stesso editore
    @ManyToOne
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;
}
