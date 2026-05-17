package com.lakshman.storebook.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.lakshman.storebook.dto.ApiResponse;
import com.lakshman.storebook.dto.ApiResponseWithPagination;
import com.lakshman.storebook.entity.Book;
import com.lakshman.storebook.service.BookService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/authors/{authorId}/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    // /authors/{{authorId}}/books?page=0&size=10&sort=title,asc&sort=price,desc
    // spring internally maps the query params in the pageable
    public ResponseEntity<ApiResponseWithPagination<List<Book>>> getAllBooks(
            @PathVariable Long authorId, Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.getAllBooks(authorId, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(
            @PathVariable Long authorId, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.getBookById(authorId, id));
    }

    // we could use the DTO here for the strict validation
    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(
            @PathVariable Long authorId, @RequestBody Book book) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(authorId, book));
    }

    // we could use the DTO here for the strict validation

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(
            @PathVariable Long authorId, @PathVariable Long id, @RequestBody Book book) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.updateBook(authorId, id, book));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(
            @PathVariable Long authorId, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.deleteBook(authorId, id));
    }
}