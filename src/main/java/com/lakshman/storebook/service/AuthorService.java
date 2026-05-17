package com.lakshman.storebook.service;

import org.springframework.stereotype.Service;

import com.lakshman.storebook.dto.ApiResponse;
import com.lakshman.storebook.dto.AuthorRequestDto;
import com.lakshman.storebook.dto.ResponseBuilder;
import com.lakshman.storebook.entity.Author;
import com.lakshman.storebook.exception.ResourceNotFoundException;
import com.lakshman.storebook.repository.AuthorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public ApiResponse<Author> createAuthor(AuthorRequestDto author) {

        Author createdAuthor = new Author();
        createdAuthor.setEmail(author.getEmail());
        createdAuthor.setName(author.getName());
        createdAuthor = authorRepository.save(createdAuthor);

        return ResponseBuilder.buildSuccessReponse(createdAuthor, "Author created successfully");
    }

    public Author getAuthorById(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Author not found with id: " + id));
        return author;
    }
}
