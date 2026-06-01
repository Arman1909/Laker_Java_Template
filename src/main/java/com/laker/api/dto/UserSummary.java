package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UserSummary(
        @JsonProperty("user_id") String userId,
        @JsonProperty("first_name") String firstName,
        @JsonProperty("last_name") String lastName,
        String email,
        String status
) {
}
