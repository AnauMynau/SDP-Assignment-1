package com.example.report;

public record Section (String heading, String body){
    public Section {
        if (heading == null || heading.isBlank())
            throw new IllegalArgumentException("heading is required");
        if (body == null) body = "";
    }

}
