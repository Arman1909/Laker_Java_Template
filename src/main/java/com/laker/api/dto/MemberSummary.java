package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MemberSummary(
        @JsonProperty("member_id") String memberId,
        @JsonProperty("first_name") String firstName,
        @JsonProperty("last_name") String lastName,
        String status
) {
}
