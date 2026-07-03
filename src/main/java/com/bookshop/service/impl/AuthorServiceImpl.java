package com.bookshop.service.impl;

import com.bookshop.dto.AuthorCreateRequest;
import com.bookshop.dto.AuthorResponse;
import com.bookshop.exception.ResourceNotFoundException;
import com.bookshop.mappers.AuthorMapper;
import com.bookshop.repository.AuthorRepository;
import com.bookshop.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    @Override
    public List<AuthorResponse> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(authorMapper::authorToAuthorResponse)
                .toList();
    }

    @Override
    public AuthorResponse createAuthor(AuthorCreateRequest request) {
        return authorMapper.authorToAuthorResponse(
                authorRepository.save(
                        authorMapper.authorCreateRequestToAuthor(request)
                )
        );
    }

    @Override
    public void deleteAuthor(Long id) {
        authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        authorRepository.deleteById(id);
    }
}