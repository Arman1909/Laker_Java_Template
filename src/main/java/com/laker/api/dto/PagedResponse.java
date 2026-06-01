package com.laker.api.dto;

import java.util.List;
import org.springframework.data.domain.Page;

public class PagedResponse<T> {

    private final List<T> data;
    private final PaginationMeta pagination;

    private PagedResponse(List<T> data, PaginationMeta pagination) {
        this.data = data;
        this.pagination = pagination;
    }

    public static <T> PagedResponse<T> of(List<T> data, int page, int pageSize, long total) {
        return new PagedResponse<>(data, PaginationMeta.build(page, pageSize, total));
    }

    public static <T> PagedResponse<T> fromPage(Page<?> sourcePage, List<T> data) {
        return of(data, sourcePage.getNumber() + 1, sourcePage.getSize(), sourcePage.getTotalElements());
    }

    public List<T> getData() {
        return data;
    }

    public PaginationMeta getPagination() {
        return pagination;
    }
}
