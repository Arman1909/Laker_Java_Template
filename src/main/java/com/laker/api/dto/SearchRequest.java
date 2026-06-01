package com.laker.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class SearchRequest<T> {

    @Valid
    @NotNull
    private T searchRequest;

    @Valid
    private SortRequest sort = new SortRequest();

    @Valid
    private PaginationRequest pagination = new PaginationRequest();

    public T getSearchRequest() {
        return searchRequest;
    }

    public void setSearchRequest(T searchRequest) {
        this.searchRequest = searchRequest;
    }

    public SortRequest getSort() {
        return sort == null ? new SortRequest() : sort;
    }

    public void setSort(SortRequest sort) {
        this.sort = sort;
    }

    public PaginationRequest getPagination() {
        return pagination == null ? new PaginationRequest() : pagination;
    }

    public void setPagination(PaginationRequest pagination) {
        this.pagination = pagination;
    }
}
