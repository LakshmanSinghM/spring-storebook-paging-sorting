package com.lakshman.storebook.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@AllArgsConstructor
@Setter
public class ApiResponse<T> {
    private T data;
    private String message;
    private boolean success;
}