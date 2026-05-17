package com.lakshman.storebook.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.lakshman.storebook.dto.ApiResponse;
import com.lakshman.storebook.dto.ApiResponseWithPagination;
import com.lakshman.storebook.dto.ResponseBuilder;
import com.lakshman.storebook.entity.Author;
import com.lakshman.storebook.entity.Book;
import com.lakshman.storebook.exception.ResourceNotFoundException;
import com.lakshman.storebook.repository.BookRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public ApiResponseWithPagination<List<Book>> getAllBooks(Long authorId, Pageable pageable) {
        authorService.getAuthorById(authorId);
        Page<Book> booksPage = bookRepository.findByAuthorId(authorId, pageable);

        return ResponseBuilder.buildSuccessReponsePaginated(booksPage, "Books retrieved successfully");
    }

    public ApiResponse<Book> getBookById(Long authorId, Long id) {
        authorService.getAuthorById(authorId);
        Book book = bookRepository.findByIdAndAuthorId(id, authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id + " for author id: " + authorId));
        
        return ResponseBuilder.buildSuccessReponse(book, "Book retrieved successfully");
    }

    public ApiResponse<Book> createBook(Long authorId, Book book) {
        Author author = authorService.getAuthorById(authorId);
        book.setAuthor(author);
        Book savedBook = bookRepository.save(book);
        
        return ResponseBuilder.buildSuccessReponse(savedBook, "Book created successfully");
    }

    public ApiResponse<Book> updateBook(Long authorId, Long id, Book book) {
        authorService.getAuthorById(authorId);
        Book existingBook = bookRepository.findByIdAndAuthorId(id, authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id + " for author id: " + authorId));

        existingBook.setTitle(book.getTitle());
        existingBook.setDescription(book.getDescription());
        existingBook.setPrice(book.getPrice());

        Author author = authorService.getAuthorById(authorId);
        existingBook.setAuthor(author);

        Book updatedBook = bookRepository.save(existingBook);
        return ResponseBuilder.buildSuccessReponse(updatedBook, "Book updated successfully");
    }

    public ApiResponse<Void> deleteBook(Long authorId, Long id) {
        authorService.getAuthorById(authorId);
        Book existingBook = bookRepository.findByIdAndAuthorId(id, authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id + " for author id: " + authorId));
        
        bookRepository.delete(existingBook);
        return ResponseBuilder.buildSuccessReponse(null, "Book deleted successfully");
    }
}