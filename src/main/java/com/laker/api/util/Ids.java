package com.laker.api.util;

import java.util.Optional;

public final class Ids {

    private Ids() {
    }

    public static Optional<Long> parseLong(String value) {
        if (value == null || value.isBlank()) {
            return Optional.empty();
        }
        try {
            return Optional.of(Long.parseLong(value));
        } catch (NumberFormatException ex) {
            return Optional.of(-1L);
        }
    }
}
