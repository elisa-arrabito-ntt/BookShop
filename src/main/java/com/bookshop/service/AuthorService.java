package com.bookshop.service;

import com.bookshop.dto.AuthorCreateRequest;
import com.bookshop.dto.AuthorResponse;

import java.util.List;

public interface AuthorService {
    List<AuthorResponse> getAllAuthors();
    AuthorResponse createAuthor(AuthorCreateRequest request);
    void deleteAuthor(Long id);
}