## Overview del progetto
BookShop è un servizio REST sviluppato con Spring Boot che gestisce l’inventario di una libreria.
Il sistema consente la gestione di libri, autori ed editori, con operazioni di CRUD e aggiornamento delle informazioni di inventario.
La persistenza dei dati è garantita da un database PostgreSQL.

## Architettura
- Controller: REST endpoints
- Service: business logic
- Repository: JPA access

## Domain
- Book (id, title, author, publisher, price, pages, quantity)
  - relazione Book-Author (ManyToOne)
  - relazione Book-Publisher (ManyToOne)
- Author (id, name, surname, birthDate)
  - relazione Author-Book (OneToMany)
- Publisher (id, name, headquartersAddress)
  - relazione Publisher-Book (OneToMany)

## API endpoints
### BOOKS
- GET /books → lista libri
- POST /books → crea libro
- DELETE /books/{id} → elimina libro
- PATCH /books/{id}/quantity → aggiorna quantità

### AUTHORS
- GET /authors → lista autori
- POST /authors → crea autore
- DELETE /authors/{id} → elimina autore

### PUBLISHERS
- GET /publishers → lista editori   
- POST /publishers → crea editore
- DELETE /publishers/{id} → elimina editore
- PATCH /publishers/{id}/address → aggiorna sede centrale


## Tecnologie e librerie
- **Lombok** – libreria per ridurre il boilerplate nel codice (getter, setter, costruttori, ecc.)
- **MapStruct** – libreria per il mapping tra entità e DTO in modo type-safe
- **Jakarta Bean Validation** – validazione degli input tramite annotazioni (`@NotBlank`, `@NotNull`, `@Positive`, ecc.)
- **Springdoc OpenAPI** – generazione automatica della documentazione API (Swagger UI)