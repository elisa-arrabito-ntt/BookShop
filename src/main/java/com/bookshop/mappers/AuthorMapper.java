package com.bookshop.mappers;

import com.bookshop.domain.Author;
import com.bookshop.dto.AuthorCreateRequest;
import com.bookshop.dto.AuthorResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    Author authorCreateRequestToAuthor(AuthorCreateRequest request);

    AuthorResponse authorToAuthorResponse(Author author);
}