package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ClaimSummary(
        @JsonProperty("auth_num") String authNum,
        @JsonProperty("rx_number") String rxNumber,
        @JsonProperty("member_id") String memberId,
        String status
) {
}
