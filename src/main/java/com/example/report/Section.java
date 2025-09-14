package com.example.report;

import java.util.Objects;

public final class Section {
    private final String heading;
    private final String body;

    private Section(String heading, String body) {
        this.heading = heading;
        this.body = body;
    }

    public String heading() { return heading; }
    public String body() { return body; }

    public static Section of(String heading, String body) {
        if (isBlank(heading)) throw new IllegalArgumentException("Section heading must not be blank");
        if (isBlank(body)) throw new IllegalArgumentException("Section body must not be blank");
        return new Section(heading.trim(), body.trim());
    }

    private static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }

    @Override public String toString() {
        return "Section{heading='%s'}".formatted(heading);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Section that)) return false;
        return Objects.equals(heading, that.heading) && Objects.equals(body, that.body);
    }

    @Override public int hashCode() { return Objects.hash(heading, body); }
}
