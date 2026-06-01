package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaginationMeta {

    private int page;

    @JsonProperty("pageSize")
    private int pageSize;

    private long total;

    @JsonProperty("totalPages")
    private int totalPages;

    @JsonProperty("hasNext")
    private boolean hasNext;

    @JsonProperty("hasPrev")
    private boolean hasPrev;

    public static PaginationMeta build(int page, int pageSize, long total) {
        int totalPages = pageSize == 0 ? 0 : (int) Math.ceil((double) total / pageSize);
        PaginationMeta meta = new PaginationMeta();
        meta.page = page;
        meta.pageSize = pageSize;
        meta.total = total;
        meta.totalPages = totalPages;
        meta.hasNext = page < totalPages;
        meta.hasPrev = page > 1;
        return meta;
    }

    public int getPage() {
        return page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public long getTotal() {
        return total;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public boolean isHasPrev() {
        return hasPrev;
    }
}
