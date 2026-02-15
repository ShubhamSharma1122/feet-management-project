package com.fleezy.dto;


import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PageDto<T> {

    private Integer pageNumber;
    private Integer pageSize;
    private Long totalCount;
    private Integer totalPages;
    private Boolean hasNextPage;
    private Boolean hasPreviousPage;

    private List<T> data;
    private String message;
    private Integer status;
}
