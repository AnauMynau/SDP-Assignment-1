package com.example.report;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DefaultReportBuilder implements ReportBuilder {

    private String title;
    private String author;
    private LocalDate createdAt =  LocalDate.now();
    private ReportFormat format = ReportFormat.PDF;
    private final List<Section> sections  = new ArrayList<>();

    @Override public ReportBuilder title(String title) {
        this.title = title; return this;
    }

    @Override public ReportBuilder author(String author) {
        this.author = author; return this;
    }

    @Override public  ReportBuilder createdAt(LocalDate date) {
        if (date != null) this.createdAt = date; return this;
    }

    @Override public ReportBuilder format(ReportFormat format) {
        if(format != null) this.format = format; return this;
    }

    @Override public ReportBuilder addSection(Section section) {
        if (section != null) sections.add(section); return this;
    }

    @Override public Report build() {
        validate();
        return new Report(title, author, createdAt,  format, sections);
    }

    private void validate() {
        if (isBlank(title)) throw new IllegalArgumentException("title is required");
        if (isBlank(author)) throw new IllegalArgumentException("author is required");
    }
    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
