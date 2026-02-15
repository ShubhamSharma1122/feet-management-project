package com.fleezy.reponsehandler;

import com.fleezy.dto.PageDto;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseHandler {

    public static <T> ResponseEntity<PageDto<T>>
    generatePagedResponse(
            Page<T> page, String message) {

        PageDto<T> response = PageDto.<T>builder()
                .pageNumber(page.getNumber() + 1)
                .pageSize(page.getSize())
                .totalCount(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .hasNextPage(page.hasNext())
                .hasPreviousPage(page.hasPrevious())
                .data(page.getContent())
                .message(message)
                .status(HttpStatus.OK.value())
                .build();

        return ResponseEntity.ok(response);
    }
}