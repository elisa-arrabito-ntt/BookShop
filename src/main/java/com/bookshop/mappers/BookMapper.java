package com.bookshop.mappers;

import com.bookshop.domain.Book;
import com.bookshop.dto.BookCreateRequest;
import com.bookshop.dto.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {AuthorMapper.class, PublisherMapper.class})
public interface BookMapper {

    BookResponse bookToBookResponse(Book book);

    // dico a MapStruct di non provare a valorizzare dei campi durante il mapping request -> entity
    // in questo caso il mapper crea un Book senza id, author e publisher, perché questi li gestisco nel service
    // (id generato dal db, author e publisher recuperati dal db)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "publisher", ignore = true)
    Book bookCreateRequestToBook(BookCreateRequest request);
}
