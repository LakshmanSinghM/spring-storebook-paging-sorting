package com.lakshman.storebook.dto;

import java.util.List;

import org.springframework.data.domain.Page;

public class ResponseBuilder {

    public static <T> ApiResponse<T> buildSuccessReponse(T data, String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setData(data);
        response.setMessage(message);
        return response;
    }

    public static <T> ApiResponseWithPagination<List<T>> buildSuccessReponsePaginated(Page<T> page, String message) {
        ApiResponseWithPagination<List<T>> response = new ApiResponseWithPagination<>();
        response.setSuccess(true);
        response.setData(page.getContent());

        Pagination pagination = Pagination.builder()
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isLast(page.isLast())
                .build();

        response.setPagination(pagination);
        response.setMessage(message);

        return response;
    }
}