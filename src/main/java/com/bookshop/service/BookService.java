package com.bookshop.service;

import com.bookshop.dto.BookCreateRequest;
import com.bookshop.dto.BookResponse;

import java.util.List;

public interface BookService {
    BookResponse createBook(BookCreateRequest request);
    List<BookResponse> getAllBooks();
    BookResponse updateQuantity(Long bookId, int newQuantity);
    void deleteBook(Long bookId);
}