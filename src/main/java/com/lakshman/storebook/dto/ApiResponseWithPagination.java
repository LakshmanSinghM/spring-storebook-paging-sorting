package com.lakshman.storebook.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseWithPagination<T> extends ApiResponse<T> {
    private Pagination pagination;
}