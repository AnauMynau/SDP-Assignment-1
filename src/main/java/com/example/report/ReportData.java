package com.example.report;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ReportData {
    private final String title;
    private final String author;
    private final LocalDate date;
    private final List<Section> sections;
    private final String footer;

    private ReportData(String title, String author, LocalDate date, List<Section> sections, String footer) {
        this.title = title;
        this.author = author;
        this.date = date;
        this.sections = List.copyOf(sections);
        this.footer = footer;
    }

    public String title() { return title; }
    public String author() { return author; }
    public LocalDate date() { return date; }
    public List<Section> sections() { return sections; }
    public String footer() { return footer; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String title;
        private String author;
        private LocalDate date = LocalDate.now();
        private final List<Section> sections = new ArrayList<>();
        private String footer = "— End of Report —";

        public Builder title(String title) { this.title = title; return this; }
        public Builder author(String author) { this.author = author; return this; }
        public Builder date(LocalDate date) { this.date = Objects.requireNonNull(date); return this; }
        public Builder addSection(Section s) { sections.add(Objects.requireNonNull(s)); return this; }
        public Builder footer(String footer) { this.footer = footer; return this; }

        public ReportData build() {
            if (isBlank(title)) throw new IllegalArgumentException("Title must not be blank");
            if (isBlank(author)) throw new IllegalArgumentException("Author must not be blank");
            if (sections.isEmpty()) throw new IllegalArgumentException("At least one section is required");
            return new ReportData(title.trim(), author.trim(), date, sections, footer);
        }
        private static boolean isBlank(String s){ return s==null || s.trim().isEmpty(); }
    }
}
