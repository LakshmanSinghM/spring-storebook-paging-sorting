package com.lakshman.storebook.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lakshman.storebook.dto.ApiResponse;
import com.lakshman.storebook.dto.AuthorRequestDto;
import com.lakshman.storebook.entity.Author;
import com.lakshman.storebook.service.AuthorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<ApiResponse<Author>> createAuthor(@RequestBody AuthorRequestDto author) {

        return ResponseEntity.status(HttpStatus.CREATED).body(authorService.createAuthor(author));
    }

    // @GetMapping("/{id}")
    // public ResponseEntity<ApiResponse<Author>> getAuthorDetails(@PathVariable
    // Long id) {

    // return
    // ResponseEntity.status(HttpStatus.CREATED).body(authorService.createAuthor(author));
    // }
}