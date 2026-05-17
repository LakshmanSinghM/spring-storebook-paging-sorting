package com.lakshman.storebook.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class BookRequest {
    private String title;
    private String description;
    private BigDecimal price;
    private Long authorId;
}