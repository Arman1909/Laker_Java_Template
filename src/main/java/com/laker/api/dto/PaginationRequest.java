package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class PaginationRequest {

    @Min(1)
    private int page = 1;

    @JsonProperty("pageSize")
    @Min(1)
    @Max(100)
    private int pageSize = 20;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int offset() {
        return (page - 1) * pageSize;
    }
}
