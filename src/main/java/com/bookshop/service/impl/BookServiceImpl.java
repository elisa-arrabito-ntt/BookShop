package com.bookshop.service.impl;

import com.bookshop.domain.Author;
import com.bookshop.domain.Book;
import com.bookshop.domain.Publisher;
import com.bookshop.dto.BookCreateRequest;
import com.bookshop.dto.BookResponse;
import com.bookshop.exception.ResourceNotFoundException;
import com.bookshop.mappers.BookMapper;
import com.bookshop.repository.AuthorRepository;
import com.bookshop.repository.BookRepository;
import com.bookshop.repository.PublisherRepository;
import com.bookshop.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;
    private final BookMapper bookMapper;

    @Override
    public BookResponse createBook(BookCreateRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + request.getAuthorId()));

        Publisher publisher = publisherRepository.findById(request.getPublisherId())
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + request.getPublisherId()));

        Book book = bookMapper.bookCreateRequestToBook(request);
        book.setAuthor(author);
        book.setPublisher(publisher);

        Book savedBook = bookRepository.save(book);
        return bookMapper.bookToBookResponse(savedBook);
    }

    @Override
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(bookMapper::bookToBookResponse)
                .toList();
    }

    @Override
    public BookResponse updateQuantity(Long bookId, int newQuantity) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));

        book.setQuantity(newQuantity);
        Book updatedBook = bookRepository.save(book);
        return bookMapper.bookToBookResponse(updatedBook);
    }

    @Override
    public void deleteBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));
        bookRepository.delete(book);
    }
}