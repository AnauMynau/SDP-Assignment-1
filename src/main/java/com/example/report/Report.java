package com.example.report;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;


public final class Report {
    private final String title;
    private final String author;
    private final LocalDate createdAt;
    private final ReportFormat format;
    private final List<Section> sections;

    Report(String title, String author, LocalDate createdAt, ReportFormat format, List<Section> sections) {
        this.title = title;
        this.author = author;
        this.createdAt = createdAt;
        this.format = format;
        this.sections = sections == null ? List.of() :
                Collections.unmodifiableList(new ArrayList<>(sections));
    }

    public String title() { return title;}
    public String author() { return author;}
    public LocalDate createdAt() { return createdAt;}
    public ReportFormat format() { return format;}
    public List<Section> sections() { return sections;}

    @Override public String toString() {
        return "Report{" +
                "title='" + title +'\'' +
                ", author='" + author + '\'' +
                ", createdAt=" + createdAt +
                ", format=" + format +
                ", sections=" + sections +
                '}';



    }

}
