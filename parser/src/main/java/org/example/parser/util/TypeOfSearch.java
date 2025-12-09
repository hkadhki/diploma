package org.example.parser.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TypeOfSearch {
    HTTP,
    SCRIPT,
    AVAILABILITY,
    TABLE;

    @JsonCreator
    public static TypeOfSearch fromString(String value) {
        if (value == null) return HTTP;
        try {
            return TypeOfSearch.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return HTTP;
        }
    }

    @JsonValue
    public String toValue() {
        return this.name();
    }
}
