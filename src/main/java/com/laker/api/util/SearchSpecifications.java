package com.laker.api.util;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

public final class SearchSpecifications {

    private SearchSpecifications() {
    }

    public static <T> Specification<T> alwaysFalse() {
        return (root, query, builder) -> builder.disjunction();
    }

    public static <T> Specification<T> equalsIfPresent(String fieldName, Object value) {
        return (root, query, builder) -> {
            if (value == null) {
                return builder.conjunction();
            }
            if (value instanceof String stringValue && stringValue.isBlank()) {
                return builder.conjunction();
            }
            return builder.equal(root.get(fieldName), value);
        };
    }

    public static <T> Specification<T> isFalse(String fieldName) {
        return (root, query, builder) -> {
            Predicate isFalse = builder.isFalse(root.get(fieldName).as(Boolean.class));
            Predicate isNull = builder.isNull(root.get(fieldName));
            return builder.or(isFalse, isNull);
        };
    }
}
