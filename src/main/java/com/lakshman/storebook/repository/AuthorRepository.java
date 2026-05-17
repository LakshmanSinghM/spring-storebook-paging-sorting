package com.lakshman.storebook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lakshman.storebook.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

}