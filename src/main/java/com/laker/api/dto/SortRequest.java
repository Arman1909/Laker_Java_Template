package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Pattern;

public class SortRequest {

    @JsonProperty("sortBy")
    private String sortBy = "id";

    @JsonProperty("sortDir")
    @Pattern(regexp = "ASC|DESC")
    private String sortDir = "ASC";

    public String getSortBy() {
        return sortBy == null || sortBy.isBlank() ? "id" : sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortDir() {
        return sortDir == null || sortDir.isBlank() ? "ASC" : sortDir;
    }

    public void setSortDir(String sortDir) {
        this.sortDir = sortDir;
    }
}
