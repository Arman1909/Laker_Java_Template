package com.laker.api.util;

import java.util.Map;

public final class SortMapper {

    private static final Map<String, String> PROPERTY_ALIASES = Map.ofEntries(
            Map.entry("id", "id"),
            Map.entry("email", "email"),
            Map.entry("first_name", "firstName"),
            Map.entry("firstName", "firstName"),
            Map.entry("last_name", "lastName"),
            Map.entry("lastName", "lastName"),
            Map.entry("status", "status"),
            Map.entry("auth_num", "authNum"),
            Map.entry("authNum", "authNum"),
            Map.entry("rx_number", "rxNumber"),
            Map.entry("rxNumber", "rxNumber"),
            Map.entry("member_id", "memberId"),
            Map.entry("memberId", "memberId")
    );

    private SortMapper() {
    }

    public static String toEntityProperty(String requestedSortBy) {
        if (requestedSortBy == null || requestedSortBy.isBlank()) {
            return "id";
        }
        return PROPERTY_ALIASES.getOrDefault(requestedSortBy, "id");
    }
}
